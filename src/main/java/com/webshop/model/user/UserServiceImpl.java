package com.webshop.model.user;

import com.webshop.model.utils.CryptoUtils;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.sql.SQLException;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
public class UserServiceImpl implements UserService{

    private UserDAO userDAO = new UserDAO();

    @Override
    public User findUserByUsername( String username ) throws SQLException {
        return userDAO.getUserByUsername( username  );
    }

    @Override
    public List< User > getAllUsers( ) throws SQLException {
        return userDAO.findAllUsers();
    }

    @Override
    public void addUser(String username, String password) throws SQLException {
        UserRole defaultRole = UserRole.CUSTOMER;
        userDAO.createUser(username, password, defaultRole);
    }

    public User authenticateUser(String username, String password) {
        User user = userDAO.getUserByUsername(username);

        if (user != null) {
            boolean isPasswordValid =  CryptoUtils.verifyPassword(password, user.getPasswordHash());
            if(isPasswordValid){
                return user;
            } else{
                System.out.println("Invalid password" );
            }
        } else {
            System.out.println("User not found for username: " + username);
        }
        return null;
    }

    @Override
    public void deleteUser( String username ) throws SQLException {
        userDAO.deleteUser(username);
    }


}
