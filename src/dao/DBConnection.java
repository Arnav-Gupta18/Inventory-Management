package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import javax.swing.JOptionPane;

public class DBConnection {
    private static final String URL = "jdbc:sqlite:inventory.db";

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void initializeDatabase() {
        String createSuppliersTable = """
                CREATE TABLE IF NOT EXISTS suppliers (
                    id INTEGER PRIMARY KEY,
                    name TEXT NOT NULL,
                    contact TEXT NOT NULL
                )
                """;

        String createProductsTable = """
                CREATE TABLE IF NOT EXISTS products (
                    id INTEGER PRIMARY KEY,
                    name TEXT NOT NULL,
                    price REAL NOT NULL,
                    quantity INTEGER NOT NULL CHECK(quantity >= 0),
                    supplier_id INTEGER,
                    FOREIGN KEY (supplier_id) REFERENCES suppliers(id)
                )
                """;

        try (Connection connection = getConnection();
                Statement statement = connection.createStatement()) {
            statement.execute(createSuppliersTable);
            statement.execute(createProductsTable);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Database initialization failed.\nMake sure the SQLite JDBC driver is added.\n\n" + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
