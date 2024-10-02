package com.webshop.model.user;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UserDAO {
    private static final String URL = "jdbc:sqlite:database/webshop.db"; // Path to your SQLite database
    private Connection conn;

    public UserDAO( Connection conn ) {
        this.conn = conn;
    }

    private Connection connect() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return conn;
    }

    // Method to create a user
    public void createUser(String username, String role) {
        String sql = "INSERT INTO User(username, role) VALUES(?,?)";
        try (Connection conn = this.connect();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, role);
            pstmt.executeUpdate();
            System.out.println("User created successfully!");
        } catch (SQLException e) {
            System.out.println("Error creating user: " + e.getMessage());
        }
    }

    // Method to get a user by username (for example)
    public User getUserByUsername(String username) {
        // Implementation for retrieving a user by username
        return null; // Placeholder
    }

    // Other methods (e.g., updateUser, deleteUser) can be added here
}
