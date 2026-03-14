package com.train;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // Change these based on your MySQL setup
    private static final String URL = "jdbc:mysql://localhost:3306/train_reservation?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";        // your MySQL username
    private static final String PASSWORD = "vijaya@21"; // your MySQL password

    private static Connection connection = null;

    // ✅ Method to establish connection
    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("✅ Database Connected Successfully!");
            }
        } catch (SQLException e) {
            System.out.println("❌ Database Connection Failed!");
            e.printStackTrace();
        }
        return connection;
    }

    // ✅ Optional: Close connection safely
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("🔒 Database Connection Closed.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ✅ For testing (Run this once to verify connection)
    public static void main(String[] args) {
        getConnection();
        closeConnection();
    }
}
