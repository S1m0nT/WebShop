package com.webshop.model.utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {

    //TODO: Check if this is correct link for u
    //private static String URL = "jdbc:sqlite:main/java/webapp/WEB-INF/database/webshop.db";
    private static final String URL = System.getenv("DB_PATH");

    private Connection conn;

    public Connection connect( ) {
        try {
            if ( this.conn == null || this.conn.isClosed( ) ) {
                // For some reason, need to download sqlite
                Class.forName( "org.sqlite.JDBC" );

                this.conn = DriverManager.getConnection( URL );
                initDatabase(  );
                System.out.println( "Successfully connected to the database." );
            }
        } catch ( SQLException | ClassNotFoundException e ) {
            System.out.println( "Error connecting to the database: " + e.getMessage( ) );
        }
        return this.conn;
    }

    public void initDatabase() {

        // Read SQL file
        StringBuilder sqlBuilder = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(URL))) {
            String line;
            while ((line = br.readLine()) != null) {
                sqlBuilder.append(line).append("\n");
            }
        } catch (IOException e) {
            System.out.println("Error reading SQL file: " + e.getMessage());
            return;
        }

        try (Statement stmt = this.conn.createStatement()) {
            String[] sqlStatements = sqlBuilder.toString().split(";");
            for (String sql : sqlStatements) {
                if (!sql.trim().isEmpty()) {
                    stmt.execute(sql.trim());
                }
            }
            System.out.println("Database initialized successfully with SQL file.");
        } catch (SQLException e) {
            System.out.println("Error executing SQL: " + e.getMessage());
        }
    }

    public void disconnect( ) {
        try {
            if ( this.conn != null && !this.conn.isClosed( ) ) {
                this.conn.close( );
                System.out.println( "Connection is closed." );
            }
        } catch ( SQLException e ) {
            System.out.println( "Error closing the connection: " + e.getMessage( ) );
        }
    }

    public String getUrl( ) {
        return URL;
    }
}
