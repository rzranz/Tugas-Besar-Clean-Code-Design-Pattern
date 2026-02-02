package com.trading.facade;

public class DatabaseService {
    public void connect() {
        System.out.println("   [DB] Connecting to PostgreSQL...");
        System.out.println("   [DB] Connection Established.");
    }
    public void disconnect() {
        System.out.println("   [DB] Closing connection.");
    }
}