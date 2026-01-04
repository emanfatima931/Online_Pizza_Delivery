package com.pizzadeliverysystem.controller;

import com.pizzadeliverysystem.model.User;
import com.pizzadeliverysystem.service.UserService; // Import the new service
import com.pizzadeliverysystem.util.SessionManager;

public class AuthController {

    private final UserService userService;

    // The controller now depends on a UserService, which is a better design.
    public AuthController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Authenticates a user via the UserService.
     *
     * @param username The username.
     * @param password The password.
     * @return true if login succeeds, false otherwise.
     */
    public boolean login(String username, String password) {
        // Delegate the authentication logic to the service layer.
        User authenticatedUser = userService.authenticate(username, password);

        if (authenticatedUser != null) {
            SessionManager.getInstance().login(authenticatedUser);
            System.out.println("Login successful. Welcome, " + authenticatedUser.getFullName() + "!");
            return true;
        }

        System.out.println("Login failed: Invalid credentials.");
        return false;
    }

    /**
     * Logs out the current user.
     */
    public void logout() {
        SessionManager.getInstance().logout();
        System.out.println("Successfully logged out.");
    }
}
