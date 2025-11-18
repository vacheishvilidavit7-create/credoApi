package com.mycredo.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SQLiteHelper {
    private static final String DB_URL = "jdbc:sqlite:test_results.db";
    static {
        try (Connection c = DriverManager.getConnection(DB_URL)) {
            c.createStatement().execute("""
                        CREATE TABLE IF NOT EXISTS test_results (
                            id INTEGER PRIMARY KEY AUTOINCREMENT,
                            test_name TEXT UNIQUE,
                            status TEXT,
                            execution_time DATETIME
                        )
                    """);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void save(String name, String status) {
        try (Connection conn = DriverManager.getConnection(DB_URL)) {
            String sql = """
                        INSERT INTO test_results(test_name, status, execution_time)
                        VALUES (?, ?, datetime('now','localtime'))
                        ON CONFLICT(test_name)
                        DO UPDATE SET
                            status = excluded.status,
                            execution_time = datetime('now','localtime')
                    """;
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, name);
                ps.setString(2, status);
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
