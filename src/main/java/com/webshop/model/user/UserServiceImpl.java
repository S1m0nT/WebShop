package com.webshop.model.user;

import com.webshop.model.utils.CryptoUtils;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.sql.SQLException;
import java.util.List;

/**
 * The {@code UserServiceImpl} class implements the {@code UserService}
 * interface
 * and provides methods to manage users in the system, including authentication,
 * adding, retrieving, and modifying user roles.
 */
@AllArgsConstructor
@NoArgsConstructor
public class UserServiceImpl implements UserService {

    private UserDAO userDAO = new UserDAO();

    /**
     * Retrieves a user by their username.
     *
     * @param username the username of the user to retrieve
     * @return the {@code User} object if found, {@code null} otherwise
     * @throws SQLException if there is an error interacting with the database
     */
    @Override
    public User findUserByUsername(String username) throws SQLException {
        return userDAO.getUserByUsername(username);
    }

    /**
     * Retrieves all users in the system.
     *
     * @return a list of {@code User} objects
     * @throws SQLException if there is an error interacting with the database
     */
    @Override
    public List<User> getAllUsers() throws SQLException {
        return userDAO.findAllUsers();
    }

    /**
     * Adds a new user to the system with the role of {@code UserRole.CUSTOMER}.
     *
     * @param username the username of the new user
     * @param password the password of the new user
     * @return {@code true} if the user was added successfully, {@code false}
     *         otherwise
     * @throws SQLException if there is an error interacting with the database
     */
    @Override
    public boolean addUser(String username, String password) throws SQLException {
        return userDAO.createUser(username, password, UserRole.CUSTOMER);
    }

    /**
     * Authenticates a user by verifying their username and password.
     *
     * @param username the username of the user to authenticate
     * @param password the password of the user to authenticate
     * @return the authenticated {@code User} object if successful, {@code null}
     *         otherwise
     */
    public User authenticateUser(String username, String password) {
        User user = userDAO.getUserByUsername(username);

        // TODO: Move this to userDAO
        if (user != null) {
            boolean isPasswordValid = CryptoUtils.verifyPassword(password, user.getPasswordHash());
            if (isPasswordValid) {
                return user;
            } else {
                System.out.println("Invalid password");
            }
        } else {
            System.out.println("User not found for username: " + username);
        }
        return null;
    }

    /**
     * Deletes a user from the system by username.
     *
     * @param username the username of the user to be deleted
     * @throws SQLException if there is an error interacting with the database
     */
    @Override
    public void deleteUser(String username) throws SQLException {
        userDAO.deleteUser(username);
    }

    /**
     * Changes the role of a user in the system.
     *
     * @param username the username of the user whose role is to be changed
     * @param userRole the new role to be assigned to the user
     * @throws SQLException if there is an error interacting with the database
     */
    @Override
    public void changeUserRole(String username, UserRole userRole) throws SQLException {
        userDAO.changeUserRole(username, userRole);
    }
}
