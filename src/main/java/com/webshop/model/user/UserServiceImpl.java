package com.webshop.model.user;

import java.sql.SQLException;
import java.util.List;

public class UserServiceImpl implements UserService{
    private UserDAO userDAO;

    public UserServiceImpl( UserDAO userDAO ) {
        this.userDAO = userDAO;
    }

    @Override
    public User findUserByUsername( String username ) throws SQLException {
        return userDAO.getUserByUsername( username  );
    }

    @Override
    public List< User > getAllUsers( ) throws SQLException {
        return List.of( ); //Placeholders for now
    }

    @Override
    public void addUser( User user ) throws SQLException {
        userDAO.createUser( user.getUsername(), String.valueOf( user.getUserRole() ) );
    }
}
