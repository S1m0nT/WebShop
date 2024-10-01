package com.webshop.model.user;

import java.sql.SQLException;
import java.util.List;

public interface UserService {

    //getUserById
    User findUserByUsername(String username) throws SQLException;

    List<User> getAllUsers() throws SQLException;

    void addUser(User user) throws SQLException;

    // Maybe delete user aswell?

    // Verify login with hash?


}
