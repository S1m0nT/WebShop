package com.webshop.model.user;

import com.webshop.model.utils.DatabaseConnection;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@AllArgsConstructor
@NoArgsConstructor
public class UserDAO {
    private static final String URL = "jdbc:sqlite:database/webshop.db"; // Path to your SQLite database
    private DatabaseConnection dbConnection;

    // Method to create a user
    public void createUser(String username, String role) {
        String sql = "INSERT INTO User(username, role) VALUES(?,?)";
        try (Connection conn = dbConnection.connect( );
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
