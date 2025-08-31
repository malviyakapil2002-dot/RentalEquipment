package com.model;

public class User {
    private int userId;
    private String name;
    private String role;
    private String contact;
    private String email;
    private String username;
    private String password;

    public User() {
        super();
    }

    public User(int userId, String name, String role, String contact, String email, String username, String password) {
        super();
        this.userId = userId;
        this.name = name;
        this.role = role;
        this.contact = contact;
        this.email = email;
        this.username = username;
        this.password = password;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "User [userId=" + userId + ", name=" + name + ", role=" + role +
               ", contact=" + contact + ", email=" + email +
               ", username=" + username + ", password=" + password + "]";
    }
}
