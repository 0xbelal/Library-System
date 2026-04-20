package repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConfig {
    private static final String URL = "jdbc:sqlite:library.db";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void initializeDatabase() {
        String createTableSQL = """
            CREATE TABLE IF NOT EXISTS books (
                id TEXT PRIMARY KEY,
                title TEXT NOT NULL,
                author TEXT NOT NULL,
                isbn TEXT UNIQUE,
                publicationYear INTEGER,
                isAvailable INTEGER DEFAULT 1
            );
            """;

        try (Connection conn = getConnection();
             Statement st = conn.createStatement()) {
            st.execute(createTableSQL);
            System.out.println("[DB] Database initialized and tables are ready.");
        } catch (SQLException e) {
            System.err.println("[DB Error] Could not initialize database: " + e.getMessage());
        }
    }
}