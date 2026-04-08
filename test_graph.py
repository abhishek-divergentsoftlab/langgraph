import sys
import os
from main import process_query

def test_query():
    query = "list all enquiries"
    print(f"Testing query: {query}")
    try:
        result = process_query(query)
        print("\n--- Test Result ---")
        print(f"Status: {result.get('status')}")
        print(f"Result Count: {result.get('results_count')}")
        print(f"SQL Generated: {result.get('raw_sql')}")
        # print(f"Answer Preview: {result.get('answer')[:100]}...")
    except Exception as e:
        print(f"❌ Test Failed with error: {e}")
        import traceback
        traceback.print_exc()

if __name__ == "__main__":
    test_query()
