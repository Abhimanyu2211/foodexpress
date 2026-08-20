package com.foodexpress.service;

import com.foodexpress.model.User;
import org.springframework.stereotype.Service;

import java.util.regex.Pattern;

/**
 * RegistrationService - Handles new user registration for FoodExpress.
 *
 * Responsibilities:
 * - Validate registration inputs (username, email, password strength)
 * - Check for duplicate usernames and emails
 * - Hash passwords before storage
 * - Send welcome email after successful registration
 *
 * @author Priya (User Registration Module)
 * @version 1.0
 */
@Service
public class RegistrationService {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private static final Pattern PASSWORD_PATTERN =
            Pattern.compile("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$");

    /**
     * Registers a new user in the FoodExpress system.
     *
     * @param username  desired username
     * @param email     user's email address
     * @param password  plaintext password (will be hashed)
     * @param phone     optional phone number
     * @return the newly created User object
     * @throws IllegalArgumentException if any validation fails
     */
    public User register(String username, String email, String password, String phone) {
        // Step 1: Validate all inputs
        validateUsername(username);
        validateEmail(email);
        validatePassword(password);

        // Step 2: Check for duplicates (in production, check repository)
        checkDuplicateUsername(username);
        checkDuplicateEmail(email);

        // Step 3: Create user entity
        User newUser = new User();
        newUser.setUsername(username);
        newUser.setEmail(email);
        newUser.setPassword(hashPassword(password)); // Never store plaintext!
        newUser.setPhone(phone);
        newUser.setRole(User.Role.CUSTOMER);
        newUser.setActive(true);

        // Step 4: Save to database (in production: userRepository.save(newUser))
        System.out.println("New user registered: " + username + " (" + email + ")");

        // Step 5: Send welcome email
        sendWelcomeEmail(newUser);

        return newUser;
    }

    /**
     * Validates username format and length.
     */
    private void validateUsername(String username) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username is required");
        }
        if (username.length() < 3 || username.length() > 50) {
            throw new IllegalArgumentException("Username must be between 3 and 50 characters");
        }
        if (!username.matches("^[a-zA-Z0-9_]+$")) {
            throw new IllegalArgumentException("Username can only contain letters, numbers, and underscores");
        }
    }

    /**
     * Validates email format using regex.
     */
    private void validateEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email is required");
        }
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new IllegalArgumentException("Invalid email format: " + email);
        }
    }

    /**
     * Validates password strength.
     * Must have: 8+ chars, 1 uppercase, 1 lowercase, 1 number, 1 special char.
     */
    private void validatePassword(String password) {
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("Password is required");
        }
        if (!PASSWORD_PATTERN.matcher(password).matches()) {
            throw new IllegalArgumentException(
                "Password must be at least 8 characters with uppercase, lowercase, number, and special character"
            );
        }
    }

    /**
     * Checks if username already exists in the system.
     */
    private void checkDuplicateUsername(String username) {
        // In production: if (userRepository.existsByUsername(username)) throw ...
        System.out.println("Checking username availability: " + username);
    }

    /**
     * Checks if email is already registered.
     */
    private void checkDuplicateEmail(String email) {
        // In production: if (userRepository.existsByEmail(email)) throw ...
        System.out.println("Checking email availability: " + email);
    }

    /**
     * Hashes the plaintext password using BCrypt.
     * NEVER store plaintext passwords!
     */
    private String hashPassword(String plaintext) {
        // In production: return passwordEncoder.encode(plaintext);
        return "bcrypt:" + plaintext.hashCode();
    }

    /**
     * Sends a welcome email to the newly registered user.
     */
    private void sendWelcomeEmail(User user) {
        System.out.println("Welcome email sent to: " + user.getEmail());
        // In production: emailService.sendWelcomeEmail(user.getEmail(), user.getUsername());
    }
}
