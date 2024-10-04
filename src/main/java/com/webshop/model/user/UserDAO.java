package com.webshop.model.user;

import com.webshop.model.utils.DatabaseConnection;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCrypt;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
public class UserDAO {
    private static final String URL = "jdbc:sqlite:database/webshop.db"; // Path to your SQLite database
    private DatabaseConnection dbConnection = new DatabaseConnection( );

    // Method to create a user
    public void createUser( String username, String password, UserRole role ) {

        String sql = "INSERT INTO User(username, password, role) VALUES(?,?,?)";

        try ( Connection conn = dbConnection.connect( );
              PreparedStatement pstmt = conn.prepareStatement( sql ) ) {

            String hashedPassword = BCrypt.hashpw( password, BCrypt.gensalt( ) );

            pstmt.setString( 1, username );
            pstmt.setString( 2, hashedPassword );
            pstmt.setString( 3, role.name( ) );

            pstmt.executeUpdate( );

            System.out.println( "User created successfully!" );
        } catch ( SQLException e ) {
            System.out.println( "Error creating user: " + e.getMessage( ) );
        }
    }


    // Method to get a user by username (for example)
    public User getUserByUsername( String username ) {
        String sql = "SELECT * FROM User WHERE username = ?";
        System.out.println( "Fetching user with username: " + username );

        try ( Connection conn = dbConnection.connect( ) ) {
            try ( PreparedStatement pstmt = conn.prepareStatement( sql ) ) {
                pstmt.setString( 1, username );
                ResultSet rs = pstmt.executeQuery( );

                if ( rs.next( ) ) {
                    //System.out.println( "User found: " + rs.getString( "username" ) );
                    return new User(
                            rs.getInt( "id" ),
                            rs.getString( "username" ),
                            rs.getString( "password_hash" ),
                            UserRole.valueOf( rs.getString( "role" ) )
                    );
                } else {
                    System.out.println( "No user found with username: " + username );
                }
            }
        } catch ( SQLException e ) {
            System.out.println( "SQL Exception: " + e.getMessage( ) );
            throw new RuntimeException( e );
        }
        return null;
    }

    public List<User> findAllUsers(){
        List<User> users = new ArrayList<>(  );
        String query = "SELECT * FROM User";

        try (Connection conn = dbConnection.connect( );
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setUserRole(UserRole.valueOf(rs.getString("role")));
                users.add(user);
            }
        } catch ( SQLException e ) {
            throw new RuntimeException( e );
        }
        return users;
    }

    public void deleteUser(String username){
        String query = "DELETE FROM User WHERE username = ?";
        try (Connection conn = dbConnection.connect( );
             PreparedStatement stmt = conn.prepareStatement(query)){
            stmt.setString( 1,username );
            stmt.executeUpdate();

        } catch ( SQLException e ) {
            throw new RuntimeException( e );
        }
    }


    // Other methods (e.g., updateUser, deleteUser) can be added here
}
