import os
import re
import time
import json
import operator
from typing import List, Optional, Dict, Any, Annotated, Sequence, TypedDict, Literal

from flask import Flask, request, jsonify
from flask_cors import CORS
from dotenv import load_dotenv
from langchain_core.documents import Document
from langchain_ollama import ChatOllama, OllamaEmbeddings
from langchain_core.messages import SystemMessage, HumanMessage, AIMessage, ToolMessage, BaseMessage
from langchain_community.vectorstores import Chroma
from langgraph.graph import StateGraph, END



from utils.db_connection import db_connection
# from utils.local_db import db_connection

# 1. Load Environment Variables
load_dotenv()

# 2. Configuration
ENTITY_DIR = "/opt/projects/fibc_sql_staging/ENTITY"
TOP_K_ENTITIES = 5
MAX_DB_RETRIES = 3

# 3. LLM Setup
# SQL Generation LLM
llm_sql = ChatOllama(
    model = "gpt-oss:20b",
    temperature = 0,
    max_tokens = 2000,
)

# Embeddings for Vector Store
embeddings = OllamaEmbeddings(model="nomic-embed-text")

# 4. Entity Parsing Logic
def simplify_java_to_compact(content: str) -> str:
    """Extract table name, schema, and columns from Java Entity file."""
    # Extract table and schema
    table_match = re.search(r'@Table\s*\([^)]*name\s*=\s*["\']([^"\']+)["\']', content)
    schema_match = re.search(r'@Table\s*\([^)]*schema\s*=\s*["\']([^"\']+)["\']', content)
    table = table_match.group(1) if table_match else "unknown"
    schema = schema_match.group(1) if schema_match else "public"
    
    # Extract columns: find @Column(name="...") then skip to the private type fieldName;
    cols = re.findall(r'@Column\s*\([^)]*name\s*=\s*["\']([^"\']+)["\'][^;]*;\s*private\s+(\w+)\s+(\w+);', content, re.DOTALL)
    if not cols:
        cols_raw = re.findall(r'@Column\s*\([^)]*name\s*=\s*["\']([^"\']+)["\']', content)
        col_str = ", ".join(cols_raw)
    else:
        col_str = ", ".join([f"{c[0]} ({c[1]})" for c in cols])
    
    return f"Entity: {schema}.{table}\nColumns: {col_str}"

def load_entities_to_vectorstore() -> Chroma:
    """Load all Java entities from ENTITY_DIR into a Chroma vector store."""
    if not os.path.exists(ENTITY_DIR):
        print(f"⚠️ ENTITY_DIR not found: {ENTITY_DIR}")
        return None

    documents = []
    for file_name in sorted(os.listdir(ENTITY_DIR)):
        if not file_name.endswith(".java"):
            continue

        file_path = os.path.join(ENTITY_DIR, file_name)
        with open(file_path, "r") as f:
            content = f.read()
            compact_text = simplify_java_to_compact(content)
            
        documents.append(Document(page_content=compact_text, metadata={"source": file_name}))

    if not documents:
        print("⚠️ No entity documents found to index.")
        return None

    print(f"📌 Indexing {len(documents)} entities into vectorstore...")
    vectorstore = Chroma.from_documents(
        documents,
        embedding=embeddings,
        persist_directory="./vector_db_final"
    )
    print("✅ Vectorstore initialization complete.")
    return vectorstore

# Global Vectorstore Instance
VECTORSTORE = load_entities_to_vectorstore()

# 5. Core Processing Functions

def fetch_all_entities() -> str:
    """Fetch all entity schemas directly from ENTITY_DIR."""
    if not os.path.exists(ENTITY_DIR):
        print(f"⚠️ ENTITY_DIR not found: {ENTITY_DIR}")
        return ""

    context = ""
    for file_name in sorted(os.listdir(ENTITY_DIR)):
        if not file_name.endswith(".java"):
            continue

        file_path = os.path.join(ENTITY_DIR, file_name)
        with open(file_path, "r") as f:
            content = f.read()
            compact_text = simplify_java_to_compact(content)
            context += f"Source: {file_name}\n{compact_text}\n\n"
    return context

def generate_sql(query: str, schemas: str) -> str:
    start = time.time()
    """Use LLM to generate a read-only SQL query based on relevant schemas."""
    system_prompt = f"""
    You are an Advanced PostgreSQL Expert. Generate a READ-ONLY PostgreSQL query to answer the user's question.
    Use ONLY the tables and columns provided in the RELEVANT SCHEMAS below.
    Understand the user's intent:
    - If the user asks for a single record (e.g., "who is", "the latest", "the last", "a single"), use `LIMIT 1`.
    - If the user asks for "latest" or "most recent", sort by the primary key or a relevant timestamp column in DESCending order and use `LIMIT 1`.
    - For general queries that could return multiple results, use `LIMIT 10` by default.
    
    CRITICAL GUIDELINES:
    - NEVER return raw numeric IDs (like customer_party_id, owner_id) in the final output if a descriptive name or value is available in a related table.
    - JOIN related tables to retrieve names, labels, or descriptions instead of foreign keys.
    - Use clear and professional column aliases (e.g., `p.company_name AS "Customer"`, `u.full_name AS "Owner"`).
    - Use PostgreSQL-specific case-insensitive matching: use `ILIKE` for string patterns (e.g., column ILIKE '%value%') or `LOWER(column) = LOWER('value')`.
    - Join tables using their schema prefix (e.g., `sales.enquiry JOIN auth.users`).
    - Ensure all identifiers are correctly qualified with their schema.
    - SECURITY: NEVER include sensitive columns like 'password', 'token', or 'secret' in the SELECT clause.
    - Return ONLY the PostgreSQL query code, no markdown formatting.

    COMMON JOIN HINTS:
    - `sales.enquiry.customer_party_id` -> `administration.party.company_name` OR `administration.party.first_name/last_name` (as "Customer")
    - `sales.enquiry.owner_id` -> `auth.users.full_name` (as "Owner")
    - `sales.enquiry.panel_id` -> `config.panel.panel_name` (as "Panel")
    - `sales.enquiry.product_id` -> `config.product.product_name` (as "Product")
    - `auth.users.organization_id` -> (Join if organization info is available)
    
    RELEVANT SCHEMAS:
    {schemas}
    """
    
    messages = [
        SystemMessage(content=system_prompt),
        HumanMessage(content=f"User Query: {query}")
    ]
    
    response = llm_sql.invoke(messages)
    content = response.content.strip()
    
    # Improved SQL Extraction: Look for a SELECT statement and terminate at the end of the string or common dividers
    sql_match = re.search(r'(SELECT\s+.*)', content, re.DOTALL | re.IGNORECASE)
    if sql_match:
        sql = sql_match.group(1).strip()
    else:
        # Fallback to cleaning markdown blocks
        sql = re.sub(r'```sql\n?|```', '', content).strip()
        # If it's still long and looks like it has chat, take the first line that starts with SELECT
        select_lines = [line for line in sql.split('\n') if line.strip().upper().startswith('SELECT')]
        if select_lines:
            sql = select_lines[0]
            
    # Remove any trailing explanations or common conversational phrases if they leaked through
    # Terminate at common markers or double newlines that follow the query
    if ";" in sql:
        sql = sql[:sql.find(";")+1]
    elif "\n\n" in sql:
        sql = sql[:sql.find("\n\n")].strip()
    
    # Final cleanup: Remove any remaining internal markdown or comments
    sql = re.sub(r'/\*.*?\*/', '', sql, flags=re.DOTALL)
    sql = re.sub(r'--.*$', '', sql, flags=re.MULTILINE)
    sql = sql.strip()
    
    end = time.time()
    print(f"🔍 SQL Generation Time: {end - start} seconds")
    return sql

def execute_sql(sql: str) -> List[Dict[str, Any]]:
    start = time.time()
    """Execute SQL query safely and return results as a list of dicts."""
    print(f"🔍 Executing SQL: {sql}")
    try:
        with db_connection() as conn:
            with conn.cursor() as cur:
                cur.execute(sql)
                columns = [desc[0] for desc in cur.description]
                rows = cur.fetchall()
                results = [dict(zip(columns, row)) for row in rows]
                
                # Security: Filter out sensitive columns like 'password'
                sensitive_keywords = {'password', 'secret', 'token', 'hash'}
                for res in results:
                    keys_to_remove = [k for k in res.keys() if any(kw in k.lower() for kw in sensitive_keywords)]
                    for k in keys_to_remove:
                        del res[k]
                
                return results
    except Exception as e:
        print(f"❌ SQL Execution Error: {str(e)}")
        return [{"error": str(e)}]
    finally:
        end = time.time()
        print(f"🔍 SQL Execution Time: {end - start} seconds")

def generate_natural_language_answer(query: str, results: List[Dict[str, Any]]) -> str:
    """Use LLM to generate a clear, natural language sentence from database results."""
    system_prompt = """
    You are a professional Data Analyst. Based on the USER'S QUERY and the DATABASE RESULTS provided, generate a concise, natural language answer.
    
    GUIDELINES:
    - If it's a single fact (e.g., 'who has the highest', 'how many'), provide a direct, clean sentence.
    - Format numbers nicely (e.g., use commas for large numbers).
    - If the user asks 'who' but the result is a full record, focus on the user's name but mention key context.
    - Be polite and professional.
    - Do NOT include raw JSON or list symbols in your final answer.
    """
    
    messages = [
        SystemMessage(content=system_prompt),
        HumanMessage(content=f"User Query: {query}\nDatabase Result: {results}")
    ]
    
    try:
        response = llm_sql.invoke(messages)
        return response.content.strip()
    except Exception as e:
        print(f"⚠️ Error generating natural language answer: {e}")
        return "Here is the information I found."

def format_results_statically(results: List[Dict[str, Any]], query: Optional[str] = None) -> str:
    start = time.time()
    """Fast, static HTML formatting for database results with premium aesthetics."""
    polite_message = "I'm sorry, I couldn't retrieve the information you're looking for. Please try writing your query again in a more specific or proper way, and I'll do my best to help!"

    if not results:
        return f"<div class='response-container no-data'><p>{polite_message}</p></div>"
    
    if "error" in results[0]:
        # Log the error internally but show the polite message to the user
        return f"<div class='response-container error-state'><p>{polite_message}</p></div>"

    # CSS for premium look
    css = """
    <style>
        .response-container {
            font-family: 'Segoe UI', Roboto, Helvetica, Arial, sans-serif;
            color: #2c3e50;
            line-height: 1.6;
            animation: fadeIn 0.5s ease-out;
        }
        @keyframes fadeIn { from { opacity: 0; transform: translateY(10px); } to { opacity: 1; transform: translateY(0); } }
        
        /* Natural Language Sentence */
        .simple-answer {
            background: #ffffff;
            border-left: 5px solid #667eea;
            padding: 1.5rem;
            border-radius: 12px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.05);
            font-size: 1.1rem;
            color: #2d3748;
            margin: 10px 0;
            font-weight: 500;
        }

        /* Table Styles */
        .table-wrapper {
            overflow-x: auto;
            border-radius: 12px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.08);
            margin: 20px 0;
            background: rgba(255, 255, 255, 0.7);
            backdrop-filter: blur(10px);
            border: 1px solid rgba(255, 255, 255, 0.3);
        }
        table {
            width: 100%;
            border-collapse: collapse;
            text-align: left;
        }
        th {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 14px 18px;
            font-weight: 600;
            text-transform: uppercase;
            font-size: 0.85rem;
            letter-spacing: 0.5px;
        }
        td {
            padding: 12px 18px;
            border-bottom: 1px solid #edf2f7;
            font-size: 0.95rem;
        }
        tr:last-child td { border-bottom: none; }
        tr:nth-child(even) { background-color: rgba(247, 250, 252, 0.5); }
        tr:hover { background-color: rgba(237, 242, 247, 0.8); transition: background 0.2s; }

        /* Card Styles for single row */
        .card-view {
            background: white;
            border-radius: 16px;
            padding: 24px;
            box-shadow: 0 15px 35px rgba(0,0,0,0.05);
            border-left: 5px solid #667eea;
            margin: 20px 0;
        }
        .card-item {
            display: flex;
            margin-bottom: 10px;
            border-bottom: 1px solid #f7fafc;
            padding-bottom: 8px;
        }
        .card-label {
            font-weight: 700;
            width: 150px;
            color: #4a5568;
            font-size: 0.9rem;
        }
        .card-value {
            color: #2d3748;
            flex: 1;
        }
        
        .no-data, .error-state {
            padding: 20px;
            border-radius: 12px;
            background: #fff5f5;
            color: #c53030;
            border: 1px solid #feb2b2;
        }
    </style>
    """

    html = css + "<div class='response-container'>"
    
    # Logic Branching
    is_single_row = len(results) == 1
    is_simple_query = is_single_row and len(results[0]) <= 3 and query is not None

    if is_simple_query:
        # Natural Language Summary for simple facts
        sentence = generate_natural_language_answer(query, results)
        html += f"<div class='simple-answer'>{sentence}</div>"
    elif is_single_row:
        # Card View for single result with many details
        html += "<div class='card-view'>"
        for key, value in results[0].items():
            formatted_key = key.replace('_', ' ').title()
            html += f"<div class='card-item'><span class='card-label'>{formatted_key}</span><span class='card-value'>{value}</span></div>"
        html += "</div>"
    else:
        # Table View for multiple results
        html += "<div class='table-wrapper'><table><thead><tr>"
        for col in results[0].keys():
            formatted_col = col.replace('_', ' ').title()
            html += f"<th>{formatted_col}</th>"
        html += "</tr></thead><tbody>"
        
        for row in results:
            html += "<tr>"
            for val in row.values():
                html += f"<td>{val if val is not None else '-'}</td>"
            html += "</tr>"
        html += "</tbody></table></div>"
    
    html += "</div>"
    end = time.time()
    print(f"🔍 Results Formatting Time: {end - start} seconds")
    return html


def generate_suggestions(query: str, schemas: str) -> List[str]:
    """Generate follow-up questions based on the user query and relevant schema."""
    system_prompt = f"""
    You are an AI assistant that suggests follow-up questions to help users explore a database.
    Based on the user's PREVIOUS QUERY and the RELEVANT SCHEMAS provided, generate exactly 3-4 natural language follow-up questions.
    
    CRITICAL GUIDELINES:
    - DO NOT include table names (like 'sales.enquiry') or column names (like 'enquiry_id') in the suggestions.
    - DESCRIBE data in plain English (e.g., instead of 'enquiry_id', say 'enquiry details' or 'reference').
    - Questions should be diverse (e.g., summary, detailed lookup, comparison).
    - Ensure questions are logically connected to the user's focus but explore different angles.
    - Return ONLY a JSON list of strings, no other text.
    
    RELEVANT SCHEMAS:
    {schemas}
    """
    
    messages = [
        SystemMessage(content=system_prompt),
        HumanMessage(content=f"Previous Query: {query}")
    ]
    
    try:
        response = llm_sql.invoke(messages)
        content = response.content.strip()
        # Try to find a JSON list in the response
        match = re.search(r'\[\s*".*"\s*\]', content, re.DOTALL)
        if match:
            import json
            return json.loads(match.group(0))
        # Fallback: if no clear JSON list, split by lines if they look like questions
        lines = [line.strip().strip('123456789. "-') for line in content.split('\n') if '?' in line]
        return lines[:4] if lines else []
    except Exception as e:
        print(f"⚠️ Error generating suggestions: {e}")
        return []

# 5. Multi-Agent System (LangGraph)

# --- State Definition ---
class AgentState(TypedDict):
    """The state of the multi-agent system."""
    messages: Annotated[Sequence[BaseMessage], operator.add]
    next: str
    schemas: str
    sql: str
    results: List[Dict[str, Any]]
    final_response: str

# --- Node Helpers ---

def get_last_message_content(state: AgentState) -> str:
    """Helper to get the content of the last human message."""
    for message in reversed(state["messages"]):
        if isinstance(message, HumanMessage):
            return message.content
    return ""

# --- Agent Nodes ---

def retriever_node(state: AgentState):
    """Agent: Fetches the database schemas."""
    print("🤖 Agent: Retriever")
    schemas = fetch_all_entities()
    return {
        "schemas": schemas,
        "messages": [AIMessage(content="Retrieved database schemas for relevant entities.")]
    }

def sql_generator_node(state: AgentState):
    """Agent: Generates PostgreSQL queries."""
    print("🤖 Agent: SQL Generator")
    query = get_last_message_content(state)
    schemas = state.get("schemas", "")
    
    if not schemas:
        # Fallback if retriever didn't run or failed
        schemas = fetch_all_entities()
    
    sql = generate_sql(query, schemas)
    return {
        "sql": sql,
        "messages": [AIMessage(content=f"Generated SQL: {sql}")]
    }

def executor_node(state: AgentState):
    """Agent: Executes SQL in the database."""
    print("🤖 Agent: Executor")
    sql = state.get("sql", "")
    if not sql:
        return {"messages": [AIMessage(content="No SQL query found to execute.")]}
    
    results = execute_sql(sql)
    return {
        "results": results,
        "messages": [AIMessage(content=f"Executed SQL. Found {len(results)} rows.")]
    }

def analyst_node(state: AgentState):
    """Agent: Formats results into HTML/Natural Language."""
    print("🤖 Agent: Analyst")
    query = get_last_message_content(state)
    results = state.get("results", [])
    
    html_response = format_results_statically(results, query=query)
    return {
        "final_response": html_response,
        "messages": [AIMessage(content="Formatted the results into the final response.")]
    }

# --- Supervisor Node ---

members = ["Retriever", "SQLGenerator", "Executor", "Analyst"]
options = ["FINISH"] + members

system_prompt = (
    "You are a supervisor tasked with managing a conversation between the"
    f" following workers: {members}. Given the following user request,"
    " respond with the worker to act next. Each worker will perform a"
    " specific task and report back. \n\n"
    "ROUTING LOGIC:\n"
    "1. If schemas are missing, call Retriever.\n"
    "2. If SQL is missing but schemas are available, call SQLGenerator.\n"
    "3. If SQL is generated but results are missing, call Executor.\n"
    "4. If results are available but the final response is missing, call Analyst.\n"
    "5. If the final response is ready, call FINISH.\n\n"
    "ALWAYS return a JSON object with a 'next' key."
)

def supervisor_node(state: AgentState):
    """The supervisor that routes to the next agent."""
    print("🧠 Supervisor: Deciding next step...")
    
    # Manual routing logic for reliability with smaller models
    # This replaces the need for the LLM to strictly follow a JSON format if it fails
    if not state.get("schemas"):
        next_agent = "Retriever"
    elif not state.get("sql"):
        next_agent = "SQLGenerator"
    elif state.get("results") is None: # handle empty list as valid results
        next_agent = "Executor"
    elif not state.get("final_response"):
        next_agent = "Analyst"
    else:
        next_agent = "FINISH"
    
    print(f"👉 Next: {next_agent}")
    return {"next": next_agent}

# --- Graph Construction ---

workflow = StateGraph(AgentState)

# Add nodes
workflow.add_node("Retriever", retriever_node)
workflow.add_node("SQLGenerator", sql_generator_node)
workflow.add_node("Executor", executor_node)
workflow.add_node("Analyst", analyst_node)
workflow.add_node("Supervisor", supervisor_node)

# Add edges
workflow.add_edge("Retriever", "Supervisor")
workflow.add_edge("SQLGenerator", "Supervisor")
workflow.add_edge("Executor", "Supervisor")
workflow.add_edge("Analyst", "Supervisor")

# Add conditional edges
workflow.add_conditional_edges(
    "Supervisor",
    lambda x: x["next"],
    {
        "Retriever": "Retriever",
        "SQLGenerator": "SQLGenerator",
        "Executor": "Executor",
        "Analyst": "Analyst",
        "FINISH": END
    }
)

# Set entry point
workflow.set_entry_point("Supervisor")

# Compile
graph = workflow.compile()

# --- Updated Process Query ---

def process_query(query: str) -> Dict[str, Any]:
    """Complete pipeline using LangGraph Multi-Agent system."""
    start_time = time.time()
    
    inputs = {
        "messages": [HumanMessage(content=query)],
        "schemas": "",
        "sql": "",
        "results": None,
        "final_response": ""
    }
    
    print(f"\n🚀 Starting Multi-Agent Workflow for query: {query}")
    
    # Run the graph
    final_state = graph.invoke(inputs)
    
    total_time = time.time() - start_time
    print(f"✅ Workflow completed in {total_time:.2f}s")
    
    return {
        "answer": final_state.get("final_response", ""),
        "raw_sql": final_state.get("sql", ""),
        "results_count": len(final_state.get("results", [])) if final_state.get("results") else 0,
        "status": "success"
    }

# 6. Flask API
app = Flask(__name__)
CORS(app)

@app.route("/api/query", methods=["POST"])
def query_endpoint():
    """POST endpoint to process user queries."""
    try:
        data = request.get_json()
        if not data or "query" not in data:
            return jsonify({"status": "error", "error": "Query is required"}), 400
        
        query = data.get("query")
        print(f"\n--- NEW QUERY: {query} ---")
        
        result = process_query(query)
        return jsonify(result), 200
        
    except Exception as e:
        print(f"❌ API Error: {str(e)}")
        return jsonify({"status": "error", "error": str(e)}), 500

@app.route("/health", methods=["GET"])
def health():
    return jsonify({"status": "healthy"}), 200

if __name__ == "__main__":
    app.run(host="0.0.0.0", port=8008, debug=True)
