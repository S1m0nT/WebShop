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
    public boolean createUser( String username, String password, UserRole role ) throws SQLException {

        if(isUsernameTaken( username )){
            System.out.println("Username already taken" );
            return false;
        }


        String sql = "INSERT INTO User(username, password_hash, role) VALUES(?,?,?)";

        try ( Connection conn = dbConnection.connect( );
              PreparedStatement pstmt = conn.prepareStatement( sql ) ) {

            String hashedPassword = BCrypt.hashpw( password, BCrypt.gensalt( ) );

            pstmt.setString( 1, username );
            pstmt.setString( 2, hashedPassword );
            pstmt.setString( 3, role.name( ) );

            pstmt.executeUpdate( );

            System.out.println( "User created successfully!" );
            return true;
        } catch ( SQLException e ) {
            System.out.println( "Error creating user: " + e.getMessage( ) );
            return false;
        }
    }

    private boolean isUsernameTaken(String username) throws SQLException{
        String query = "SELECT COUNT(*) FROM User WHERE username = ?";

        try(Connection conn = dbConnection.connect( );
            PreparedStatement pstmt = conn.prepareStatement(query)) {

                pstmt.setString(1, username);
                ResultSet rs = pstmt.executeQuery();
                rs.next();
                int count = rs.getInt(1);

                return count > 0;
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

    public void changeUserRole(String username, UserRole userRole) throws SQLException{
        String query = "UPDATE User SET role = ? WHERE username = ?";

        try(Connection conn = dbConnection.connect( );
            PreparedStatement pstmt = conn.prepareStatement( query)){
            pstmt.setString( 1,userRole.name() );
            pstmt.setString( 2,username );

            pstmt.executeUpdate();
        }
    }


    // Other methods (e.g., updateUser, deleteUser) can be added here
}
