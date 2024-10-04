package com.webshop.model.utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {

    // TODO: Check if this is correct link for u
    private static String URL = "jdbc:sqlite:C:/Program Files/Apache Software Foundation/Tomcat 10.1/webapps/webshop-1.0/WEB-INF/database/webshop.db"; // Development
                                                                                                                                                       // Use
                                                                                                                                                       // Only
                                                                                                                                                       // (VERY
                                                                                                                                                       // HARAM)
    // private static final String URL = System.getenv("DB_PATH");

    private Connection conn;

    public Connection connect() {
        try {
            if (this.conn == null || this.conn.isClosed()) {
                // For some reason, need to download sqlite
                Class.forName("org.sqlite.JDBC");

                this.conn = DriverManager.getConnection(URL);
                System.out.println("Successfully connected to the database.");
            }
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("Error connecting to the database: " + e.getMessage());
        }
        return this.conn;
    }

    public void disconnect() {
        try {
            if (this.conn != null && !this.conn.isClosed()) {
                this.conn.close();
                System.out.println("Connection is closed.");
            }
        } catch (SQLException e) {
            System.out.println("Error closing the connection: " + e.getMessage());
        }
    }

    public String getUrl() {
        return URL;
    }
}
