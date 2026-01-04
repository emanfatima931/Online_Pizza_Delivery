package com.pizzadeliverysystem.util;

import com.pizzadeliverysystem.model.User;

/**
 * Manages the current user's session in a non-web application.
 * This class uses the Singleton design pattern to ensure there is only one
 * session manager instance throughout the application.
 */
public final class SessionManager {

    // 1. The single, static instance of the class
    private static SessionManager instance;

    // 2. The state being managed: the currently logged-in user
    private User loggedInUser;

    // 3. A private constructor to prevent anyone else from creating an instance
    private SessionManager() {
        this.loggedInUser = null; // Initially, no one is logged in
    }

    /**
     * Provides a global access point to the single instance of SessionManager.
     * This is the "getInstance" method.
     *
     * @return The single instance of SessionManager.
     */
    public static SessionManager getInstance() {
        if (instance == null) {
            // Create the instance only if it doesn't exist yet
            instance = new SessionManager();
        }
        return instance;
    }

    /**
     * Sets the currently logged-in user.
     * This is the correct login method that accepts a User object.
     *
     * @param user The user object who has successfully authenticated.
     */
    public void login(User user) {
        if (user != null) {
            this.loggedInUser = user;
        } else {
            // It's good practice to handle the case where a null user is passed
            throw new IllegalArgumentException("User cannot be null for login.");
        }
    }

    /**
     * Clears the current session by setting the logged-in user to null.
     */
    public void logout() {
        this.loggedInUser = null;
    }

    /**
     * Retrieves the user who is currently logged in.
     *
     * @return The logged-in User object, or null if no one is logged in.
     */
    public User getLoggedInUser() {
        return this.loggedInUser;
    }

    /**
     * Checks if a user is currently logged in.
     *
     * @return true if a user is logged in, false otherwise.
     */
    public boolean isLoggedIn() {
        return this.loggedInUser != null;
    }
}
