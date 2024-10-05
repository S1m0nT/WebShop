package com.webshop.model.user;

import com.webshop.model.utils.DatabaseConnection;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCrypt;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * The {@code UserDAO} class provides data access methods for managing users
 * in the database, including creating, retrieving, updating, and deleting
 * users.
 */
@AllArgsConstructor
@NoArgsConstructor
public class UserDAO {
    private static final String URL = "jdbc:sqlite:database/webshop.db"; // Path to your SQLite database
    private DatabaseConnection dbConnection = new DatabaseConnection();

    /**
     * Creates a new user in the database with a hashed password.
     *
     * @param username the username of the new user
     * @param password the password of the new user
     * @param role     the role of the new user
     * @return {@code true} if the user is created successfully, {@code false}
     *         otherwise
     * @throws SQLException if there is an error interacting with the database
     */
    public boolean createUser(String username, String password, UserRole role) throws SQLException {
        if (isUsernameTaken(username)) {
            System.out.println("Username already taken");
            return false;
        }

        String sql = "INSERT INTO User(username, password_hash, role) VALUES(?,?,?)";

        try (Connection conn = dbConnection.connect();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());

            pstmt.setString(1, username);
            pstmt.setString(2, hashedPassword);
            pstmt.setString(3, role.name());

            pstmt.executeUpdate();
            System.out.println("User created successfully!");
            return true;
        } catch (SQLException e) {
            System.out.println("Error creating user: " + e.getMessage());
            return false;
        }
    }

    /**
     * Checks if a username is already taken.
     *
     * @param username the username to check
     * @return {@code true} if the username is taken, {@code false} otherwise
     * @throws SQLException if there is an error interacting with the database
     */
    private boolean isUsernameTaken(String username) throws SQLException {
        String query = "SELECT COUNT(*) FROM User WHERE username = ?";

        try (Connection conn = dbConnection.connect();
                PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            rs.next();
            int count = rs.getInt(1);

            return count > 0;
        }
    }

    /**
     * Retrieves a user by their username.
     *
     * @param username the username of the user to retrieve
     * @return the {@code User} object if found, {@code null} otherwise
     */
    public User getUserByUsername(String username) {
        String sql = "SELECT * FROM User WHERE username = ?";
        System.out.println("Fetching user with username: " + username);

        try (Connection conn = dbConnection.connect()) {
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, username);
                ResultSet rs = pstmt.executeQuery();

                if (rs.next()) {
                    return new User(
                            rs.getInt("id"),
                            rs.getString("username"),
                            rs.getString("password_hash"),
                            UserRole.valueOf(rs.getString("role")));
                } else {
                    System.out.println("No user found with username: " + username);
                }
            }
        } catch (SQLException e) {
            System.out.println("SQL Exception: " + e.getMessage());
            throw new RuntimeException(e);
        }
        return null;
    }

    /**
     * Retrieves a user by their ID.
     *
     * @param userId the ID of the user to retrieve
     * @return the {@code User} object if found, {@code null} otherwise
     */
    public User getUserById(int userId) {
        String sql = "SELECT * FROM User WHERE id = ?";
        System.out.println("Fetching user with ID: " + userId);

        try (Connection conn = dbConnection.connect()) {
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, userId);
                ResultSet rs = pstmt.executeQuery();

                if (rs.next()) {
                    return new User(
                            rs.getInt("id"),
                            rs.getString("username"),
                            rs.getString("password_hash"),
                            UserRole.valueOf(rs.getString("role")));
                } else {
                    System.out.println("No user found with ID: " + userId);
                }
            }
        } catch (SQLException e) {
            System.out.println("SQL Exception: " + e.getMessage());
            throw new RuntimeException(e);
        }
        return null;
    }

    /**
     * Retrieves all users from the database.
     *
     * @return a list of {@code User} objects
     */
    public List<User> findAllUsers() {
        List<User> users = new ArrayList<>();
        String query = "SELECT * FROM User";

        try (Connection conn = dbConnection.connect();
                PreparedStatement ps = conn.prepareStatement(query);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setUserRole(UserRole.valueOf(rs.getString("role")));
                users.add(user);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return users;
    }

    /**
     * Deletes a user from the database by username.
     *
     * @param username the username of the user to be deleted
     */
    public void deleteUser(String username) {
        String query = "DELETE FROM User WHERE username = ?";
        try (Connection conn = dbConnection.connect();
                PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, username);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Changes the role of a user.
     *
     * @param username the username of the user whose role is to be changed
     * @param userRole the new role to be assigned to the user
     * @throws SQLException if there is an error interacting with the database
     */
    public void changeUserRole(String username, UserRole userRole) throws SQLException {
        String query = "UPDATE User SET role = ? WHERE username = ?";

        try (Connection conn = dbConnection.connect();
                PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, userRole.name());
            pstmt.setString(2, username);

            pstmt.executeUpdate();
        }
    }

    // Other methods (e.g., updateUser, deleteUser) can be added here
}
