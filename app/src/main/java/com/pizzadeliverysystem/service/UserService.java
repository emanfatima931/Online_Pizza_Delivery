package com.pizzadeliverysystem.service;

import com.pizzadeliverysystem.model.User;
import java.util.HashMap;
import java.util.Map;

// In a real app, this service would talk to a database.
public class UserService {
    // Using a simple map to simulate a user database.
    private final Map<String, User> userDatabase = new HashMap<>();

    public UserService() {
        // Initialize with a default admin user. Passwords should be hashed in a real DB.
        userDatabase.put("admin", new User("Admin User", "admin", "pass123", "Admin"));
        userDatabase.put("customer1", new User("John Doe", "customer1", "pizza!", "Customer"));
    }

    /**
     * Finds a user by their username and validates their password.
     * @param username The username to find.
     * @param password The password to check.
     * @return The User object if authentication is successful, otherwise null.
     */
    public User authenticate(String username, String password) {
        User user = userDatabase.get(username);
        if (user != null && user.getPassword().equals(password)) {
            return user; // Authentication successful
        }
        return null; // Authentication failed
    }
}
