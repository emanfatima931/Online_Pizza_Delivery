package com.pizzadeliverysystem.model;

/**
 * Represents a user of the system.
 * This class is a "model" or "POJO" (Plain Old Java Object).
 * It holds data and provides methods to access that data (getters).
 */
public class User {

    // Private fields to encapsulate the data
    private String fullName;
    private String username;
    private String password;
    private String role;

    // Constructor to create a new User object
    public User(String fullName, String username, String password, String role) {
        this.fullName = fullName;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    // --- GETTER METHODS ---
    // These public methods allow other classes to safely read the private fields.

    /**
     * This is the method that was missing.
     * It allows AuthController to get the user's full name.
     * @return The full name of the user.
     */
    public String getFullName() {
        return this.fullName;
    }

    /**
     * @return The username used for login.
     */
    public String getUsername() {
        return this.username;
    }

    /**
     * Note: In a real application, you might not want a public getter for a password.
     * But for this example, it's needed by the simple UserService.
     * @return The user's password.
     */
    public String getPassword() {
        return this.password;
    }

    /**
     * @return The user's role (e.g., "Admin", "Customer").
     */
    public String getRole() {
        return this.role;
    }
}
