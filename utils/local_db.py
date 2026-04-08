"""
Utility helpers for creating a local PostgreSQL connection.

Install dependencies first:
    pip install psycopg2-binary
"""

from contextlib import contextmanager
from dataclasses import dataclass
from typing import Generator, Optional
from urllib.parse import urlparse

import psycopg2
from psycopg2.extensions import connection as PgConnection

# Update this with your actual password if PostgreSQL requires authentication
# Format: postgresql://username:password@host:port/database
# Example: postgresql://postgres:mypassword@localhost:5432/fibc
DATABASE_URL = "postgresql://postgres:postgres@localhost:5432/fibc_crm"  # Using postgres user with no password


@dataclass(frozen=True)
class LocalDBConfig:
    host: str
    port: int
    database: str
    user: str
    password: Optional[str]


def parse_database_url(url: str) -> LocalDBConfig:
    """Parse a PostgreSQL connection URL into LocalDBConfig."""
    parsed = urlparse(url)
    
    # Extract database name (remove leading slash)
    database = parsed.path.lstrip('/')
    
    # Extract password (can be empty or None)
    password = parsed.password if parsed.password else None
    
    return LocalDBConfig(
        host=parsed.hostname or "localhost",
        port=parsed.port or 5432,
        database=database,
        user=parsed.username or "postgres",
        password=password,
    )


# Parse DATABASE_URL or use default local config
LOCAL_DB_CONFIG = parse_database_url(DATABASE_URL)


@contextmanager
def db_connection() -> Generator[PgConnection, None, None]:
    """
    Context manager that yields a psycopg2 connection to local database.

    Example:
        with db_connection() as conn:
            with conn.cursor() as cur:
                cur.execute("SELECT 1")
                print(cur.fetchone())
    """
    # Try using DATABASE_URL directly first (psycopg2 can parse it)
    try:
        conn = psycopg2.connect(DATABASE_URL)
    except psycopg2.OperationalError:
        # Fallback to parsed config if DATABASE_URL fails
        conn_params = {
            "host": LOCAL_DB_CONFIG.host,
            "port": LOCAL_DB_CONFIG.port,
            "database": LOCAL_DB_CONFIG.database,
            "user": LOCAL_DB_CONFIG.user,
        }
        
        # Only add password if it's provided (not None)
        if LOCAL_DB_CONFIG.password is not None:
            conn_params["password"] = LOCAL_DB_CONFIG.password
        
        conn = psycopg2.connect(**conn_params)

    try:
        yield conn
    finally:
        conn.close()


def get_connection() -> PgConnection:
    """
    Convenience helper that returns an open psycopg2 connection to local database.

    Caller is responsible for closing it when the connection is no longer needed.
    """
    # Try using DATABASE_URL directly first (psycopg2 can parse it)
    try:
        conn = psycopg2.connect(DATABASE_URL)
        return conn
    except psycopg2.OperationalError:
        # Fallback to parsed config if DATABASE_URL fails
        conn_params = {
            "host": LOCAL_DB_CONFIG.host,
            "port": LOCAL_DB_CONFIG.port,
            "database": LOCAL_DB_CONFIG.database,
            "user": LOCAL_DB_CONFIG.user,
        }
        
        # Only add password if it's provided (not None)
        if LOCAL_DB_CONFIG.password is not None:
            conn_params["password"] = LOCAL_DB_CONFIG.password
        
        conn = psycopg2.connect(**conn_params)
        return conn