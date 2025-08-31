package com.service;

import java.sql.SQLException;

import com.dao.UserDAO;
import com.model.User;

public class UserService {

    private UserDAO userDAO;

    public UserService() {
        userDAO = new UserDAO();
    }

    //Check if user already exists
    public boolean isUserExists(String username, String email) throws SQLException {
        return userDAO.checkUserExists(username, email);
    }

    //Register user (returns true if success, false if already exists)
    public boolean registerUser(User user) throws SQLException {
        if (isUserExists(user.getUsername(), user.getEmail())) {
            return false; 
        }
        userDAO.addUser(user); 
        return true;
    }

    //Authenticate user (login)
    public User login(String username, String password) throws SQLException {
        return userDAO.login(username, password);
    }
}
