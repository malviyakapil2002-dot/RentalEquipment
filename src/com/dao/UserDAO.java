package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.model.User;

public class UserDAO {

    private final String URL = "jdbc:mysql://localhost:3306/FirstJavaProject";
    private final String USER = "root";
    private final String PASS = "Kapil310423@";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // Check if user exists by username or email
    public boolean checkUserExists(String username, String email) throws SQLException {
        String sql = "SELECT COUNT(*) FROM users WHERE username = ? OR email = ?";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, email);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1) > 0; 
            }
        }
    }

    //  Add new user
    public void addUser(User us) throws SQLException {
        String sql = "INSERT INTO users(name, role, contact, email, username, password) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, us.getName());
            ps.setString(2, us.getRole());
            ps.setString(3, us.getContact());
            ps.setString(4, us.getEmail());
            ps.setString(5, us.getUsername());
            ps.setString(6, us.getPassword());
            ps.executeUpdate();
        }
    }

    //  Authenticate user (login)
    public User login(String username, String password) throws SQLException {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        User user = null;

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    user = new User();
                    user.setUserId(rs.getInt("user_id"));
                    user.setName(rs.getString("name"));
                    user.setRole(rs.getString("role"));
                    user.setContact(rs.getString("contact"));
                    user.setEmail(rs.getString("email"));
                    user.setUsername(rs.getString("username"));
                    user.setPassword(rs.getString("password"));
                }
            }
        }

        return user;
    }
}
