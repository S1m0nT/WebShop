package com.webshop.model.user;

import java.sql.SQLException;
import java.util.List;

public interface UserService {

    User findUserByUsername(String username) throws SQLException;

    List<User> getAllUsers() throws SQLException;

    boolean addUser(String username, String password) throws SQLException;

    User authenticateUser(String username, String password);

    void deleteUser(String username) throws SQLException;

    void changeUserRole(String username, UserRole userRole) throws SQLException;
}
