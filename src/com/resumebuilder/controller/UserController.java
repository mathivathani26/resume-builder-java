package com.resumebuilder.controller;

import com.resumebuilder.database.UserDAO;
import com.resumebuilder.model.User;
import com.resumebuilder.util.SessionManager;
import com.resumebuilder.util.ValidationUtil;

/**
 * Controller handling user registration, login, and profile updates.
 * Part of the MVC architecture - mediates between View and Model/DAO.
 */
public class UserController {

    private final UserDAO userDAO;

    public UserController() {
        this.userDAO = new UserDAO();
    }

    /**
     * Result wrapper for operations - holds success flag and message.
     */
    public static class Result {
        public final boolean success;
        public final String message;

        public Result(boolean success, String message) {
            this.success = success;
            this.message = message;
        }
    }

    public Result register(String username, String email, String password, String confirmPassword) {
        if (!ValidationUtil.isValidUsername(username)) {
            return new Result(false, "Username must be at least 3 characters (letters, numbers, underscore only).");
        }
        if (!ValidationUtil.isValidEmail(email)) {
            return new Result(false, "Please enter a valid email address.");
        }
        if (!ValidationUtil.isValidPassword(password)) {
            return new Result(false, "Password must be at least 6 characters.");
        }
        if (!password.equals(confirmPassword)) {
            return new Result(false, "Passwords do not match.");
        }
        if (userDAO.usernameExists(username)) {
            return new Result(false, "Username already exists. Please choose another.");
        }
        if (userDAO.emailExists(email)) {
            return new Result(false, "Email already registered. Please login instead.");
        }

        User user = new User();
        user.setUsername(username.trim());
        user.setEmail(email.trim());
        user.setPassword(password); // In production: hash this!

        boolean ok = userDAO.registerUser(user);
        return ok ? new Result(true, "Registration successful! Please login.")
                  : new Result(false, "Registration failed. Please check your database connection.");
    }

    public Result login(String username, String password) {
        if (!ValidationUtil.isNotEmpty(username) || !ValidationUtil.isNotEmpty(password)) {
            return new Result(false, "Please enter both username and password.");
        }
        User user = userDAO.loginUser(username.trim(), password);
        if (user != null) {
            SessionManager.getInstance().setCurrentUser(user);
            return new Result(true, "Login successful!");
        }
        return new Result(false, "Invalid username or password.");
    }

    public Result updatePassword(String newPassword, String confirmPassword) {
        if (!ValidationUtil.isValidPassword(newPassword)) {
            return new Result(false, "Password must be at least 6 characters.");
        }
        if (!newPassword.equals(confirmPassword)) {
            return new Result(false, "Passwords do not match.");
        }
        int userId = SessionManager.getInstance().getUserId();
        boolean ok = userDAO.updatePassword(userId, newPassword);
        return ok ? new Result(true, "Password updated successfully!")
                  : new Result(false, "Failed to update password.");
    }

    public void logout() {
        SessionManager.getInstance().logout();
    }
}
