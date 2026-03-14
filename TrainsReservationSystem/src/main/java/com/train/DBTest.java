package com.train;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBTest {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/train_reservation?useSSL=false&serverTimezone=UTC",
                "root",        // 🔹 replace with your MySQL username
                "vijaya@21" // 🔹 replace with your MySQL password
            );
            System.out.println("✅ Connected to Database!");
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
