"""
Utility helpers for creating a PostgreSQL connection through an SSH tunnel.

Install dependencies first:
    pip install sshtunnel psycopg2-binary
"""

from contextlib import contextmanager
from dataclasses import dataclass
from typing import Generator

import paramiko
import psycopg2
from psycopg2 import pool
from psycopg2.extensions import connection as PgConnection
from sshtunnel import SSHTunnelForwarder

if not hasattr(paramiko, "DSSKey"):
    class DSSKey(paramiko.RSAKey):
        """Backward-compatible stub for deprecated DSA keys."""

    paramiko.DSSKey = DSSKey  # type: ignore[attr-defined]


@dataclass(frozen=True)
class SSHConfig:
    host: str
    port: int
    username: str
    password: str


@dataclass(frozen=True)
class DBConfig:
    host: str
    port: int
    database: str
    user: str
    password: str


SSH_TUNNEL_CONFIG = SSHConfig(
    host="139.59.17.121",
    # host="192.168.1.50",
    port=22,
    username="root",
    password="Lp@26Stg02#0216FISA",
)
 
POSTGRES_CONFIG = DBConfig(
    host="localhost",
    port=5432,
    database="fibc_crm",
    user="postgres",
    password="Div@pgSQL321",
)

# ---------------------------
#   GLOBAL PERSISTENT STATE
# ---------------------------
_GLOBAL_TUNNEL = None
_GLOBAL_POOL = None

def _get_persistent_pool():
    global _GLOBAL_TUNNEL, _GLOBAL_POOL
    
    # Check if tunnel is still alive
    if _GLOBAL_TUNNEL is None or not _GLOBAL_TUNNEL.is_active:
        if _GLOBAL_TUNNEL:
            _GLOBAL_TUNNEL.stop()
        
        print("🔧 Initializing persistent SSH tunnel...")
        _GLOBAL_TUNNEL = SSHTunnelForwarder(
            (SSH_TUNNEL_CONFIG.host, SSH_TUNNEL_CONFIG.port),
            ssh_username=SSH_TUNNEL_CONFIG.username,
            ssh_password=SSH_TUNNEL_CONFIG.password,
            remote_bind_address=(POSTGRES_CONFIG.host, POSTGRES_CONFIG.port),
        )
        _GLOBAL_TUNNEL.start()
        # Reset pool if tunnel was restarted
        if _GLOBAL_POOL:
            _GLOBAL_POOL.closeall()
            _GLOBAL_POOL = None

    # Check if pool exists
    if _GLOBAL_POOL is None:
        print("🔧 Initializing persistent DB connection pool...")
        _GLOBAL_POOL = pool.SimpleConnectionPool(
            minconn=1,
            maxconn=5,
            host="127.0.0.1",
            port=_GLOBAL_TUNNEL.local_bind_port,
            database=POSTGRES_CONFIG.database,
            user=POSTGRES_CONFIG.user,
            password=POSTGRES_CONFIG.password,
        )
    
    return _GLOBAL_POOL

@contextmanager
def db_connection() -> Generator[PgConnection, None, None]:
    """
    Context manager that yields a psycopg2 connection from a persistent pool.
    Reuses the SSH tunnel and connection pool to minimize latency.
    """
    persistent_pool = _get_persistent_pool()
    conn = persistent_pool.getconn()
    try:
        yield conn
    finally:
        persistent_pool.putconn(conn)


def get_connection() -> PgConnection:
    """
    Convenience helper that returns an open psycopg2 connection.

    Caller is responsible for closing it when the connection is no longer needed.
    """

    tunnel = SSHTunnelForwarder(
        (SSH_TUNNEL_CONFIG.host, SSH_TUNNEL_CONFIG.port),
        ssh_username=SSH_TUNNEL_CONFIG.username,
        ssh_password=SSH_TUNNEL_CONFIG.password,
        remote_bind_address=(POSTGRES_CONFIG.host, POSTGRES_CONFIG.port),
    )
    tunnel.start()

    conn = psycopg2.connect(
        host="127.0.0.1",
        port=tunnel.local_bind_port,
        database=POSTGRES_CONFIG.database,
        user=POSTGRES_CONFIG.user,
        password=POSTGRES_CONFIG.password,
    )

    # Attach the tunnel so the caller can close both.
    conn._ssh_tunnel = tunnel  # type: ignore[attr-defined]
    return conn

