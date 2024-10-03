package com.webshop.model.user;

import java.sql.SQLException;
import java.util.List;

public interface UserService {

    User findUserByUsername(String username) throws SQLException;

    List<User> getAllUsers() throws SQLException;

    void addUser(String username, String password) throws SQLException;

    boolean authenticateUser(String username, String password);

    // Maybe delete user aswell?

}
