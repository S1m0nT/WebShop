package com.webshop.model.user;

import java.sql.SQLException;
import java.util.List;

/**
 * The {@code UserService} interface defines methods for managing users in the
 * system.
 * It provides functionalities for user authentication, retrieval, creation,
 * and role management.
 */
public interface UserService {

    /**
     * Finds a user by their username.
     *
     * @param username the username of the user to find
     * @return the {@code User} object if found, {@code null} otherwise
     * @throws SQLException if there is an error interacting with the database
     */
    UserDTO findUserByUsername(String username) throws SQLException;

    /**
     * Retrieves all users in the system.
     *
     * @return a list of {@code User} objects
     * @throws SQLException if there is an error interacting with the database
     */
    List<UserDTO> getAllUsers() throws SQLException;

    /**
     * Adds a new user to the system.
     *
     * @param username the username of the new user
     * @param password the password of the new user
     * @return {@code true} if the user was added successfully, {@code false}
     *         otherwise
     * @throws SQLException if there is an error interacting with the database
     */
    boolean addUser(String username, String password) throws SQLException;

    /**
     * Authenticates a user by verifying their username and password.
     *
     * @param username the username of the user to authenticate
     * @param password the password of the user to authenticate
     * @return the authenticated {@code User} object if successful, {@code null}
     *         otherwise
     */
     UserDTO authenticateUser(String username, String password);

    /**
     * Deletes a user from the system by their username.
     *
     * @param username the username of the user to delete
     * @throws SQLException if there is an error interacting with the database
     */
    void deleteUser(String username) throws SQLException;

    /**
     * Changes the role of a user in the system.
     *
     * @param username the username of the user whose role is to be changed
     * @param userRole the new role to be assigned to the user
     * @throws SQLException if there is an error interacting with the database
     */
    void changeUserRole(String username, UserRole userRole) throws SQLException;
}
