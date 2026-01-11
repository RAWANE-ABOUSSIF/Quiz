package com.gestionquiz.utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/gestion_quiz",
                    "postgres",
                    "postgres"
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
