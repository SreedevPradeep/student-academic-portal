package com.academicportal.model;

import java.sql.Timestamp;

/**
 * Abstract base class demonstrating Abstraction and serving as parent for Student and Teacher
 * Encapsulation: Private fields with getters/setters
 */
public abstract class User {
    private String userId;
    private String password;
    private String role;
    private Timestamp createdAt;

    // Constructors
    public User() {}

    public User(String userId, String password, String role) {
        this.userId = userId;
        this.password = password;
        this.role = role;
    }

    // Abstract method to be implemented by subclasses (Abstraction)
    public abstract String getDisplayInfo();

    // Abstract method for role-specific dashboard
    public abstract String getDashboardUrl();

    // Encapsulation: Getters and Setters
    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    // Common method available to all users
    public boolean validatePassword(String inputPassword) {
        // In real implementation, use BCrypt
        return this.password.equals(inputPassword);
    }

    @Override
    public String toString() {
        return "User{" +
                "userId='" + userId + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}