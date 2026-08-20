package com.foodexpress.service;

import com.foodexpress.model.User;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * LoginService - Handles user authentication for FoodExpress.
 *
 * Responsibilities:
 * - Validate user credentials (username/password)
 * - Generate JWT tokens on successful login
 * - Track login timestamps
 * - Handle login failure scenarios
 *
 * @author Rahul (Login Module)
 * @version 1.0
 */
@Service
public class LoginService {

    // Simulated token store (in production, use Redis or DB)
    private final Map<String, String> activeTokens = new HashMap<>();

    /**
     * Authenticates a user with the provided credentials.
     *
     * @param username the username attempting to log in
     * @param password the plaintext password (will be hashed and compared)
     * @return an Optional containing the user if credentials are valid
     */
    public Optional<User> authenticate(String username, String password) {
        // In production, this calls UserRepository and BCryptPasswordEncoder
        System.out.println("Authenticating user: " + username);

        // Validate inputs
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username cannot be empty");
        }
        if (password == null || password.length() < 8) {
            throw new IllegalArgumentException("Invalid password format");
        }

        // Simulate finding user and verifying password
        // Real implementation: userRepository.findByUsername(username)
        // then passwordEncoder.matches(password, user.getPassword())

        return Optional.empty(); // Placeholder for actual DB lookup
    }

    /**
     * Generates a JWT token for the authenticated user.
     *
     * @param user the authenticated user
     * @return JWT token string
     */
    public String generateToken(User user) {
        // JWT generation (in production, uses io.jsonwebtoken library)
        String token = "jwt.header." + user.getUsername() + "." + System.currentTimeMillis();
        activeTokens.put(user.getUsername(), token);
        System.out.println("JWT token generated for user: " + user.getUsername());
        return token;
    }

    /**
     * Validates a JWT token and returns the associated username.
     *
     * @param token the JWT token to validate
     * @return the username if token is valid
     */
    public String validateToken(String token) {
        // In production, parse and verify JWT signature
        return activeTokens.entrySet()
                .stream()
                .filter(e -> e.getValue().equals(token))
                .map(Map.Entry::getKey)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Invalid or expired token"));
    }

    /**
     * Logs out a user by invalidating their token.
     *
     * @param username the username to log out
     */
    public void logout(String username) {
        activeTokens.remove(username);
        System.out.println("User logged out: " + username);
    }

    /**
     * Updates the lastLoginTime field on the User entity.
     * Added in Week 3 during conflict resolution.
     *
     * @param user the user whose login time should be updated
     * @return the updated user
     */
    public User updateLastLoginTime(User user) {
        user.setLastLoginTime(LocalDateTime.now());
        System.out.println("Updated lastLoginTime for user: " + user.getUsername());
        return user;
    }
}
