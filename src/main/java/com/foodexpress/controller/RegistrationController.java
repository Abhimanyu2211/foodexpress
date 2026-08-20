package com.foodexpress.controller;

import com.foodexpress.service.RegistrationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

/**
 * RegistrationController - REST API endpoints for user registration.
 *
 * Endpoints:
 * POST /api/auth/register - Register a new user account
 *
 * @author Priya (User Registration Module)
 * @version 1.0
 */
@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class RegistrationController {

    private final RegistrationService registrationService;

    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    /**
     * Registers a new user in the FoodExpress system.
     *
     * Expected JSON body:
     * {
     *   "username": "john_doe",
     *   "email": "john@example.com",
     *   "password": "Secure@123",
     *   "phone": "9876543210"  (optional)
     * }
     *
     * @param registrationData the user's registration details
     * @return 201 Created with user info, or 400 Bad Request with validation errors
     */
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> registrationData) {
        try {
            String username = registrationData.get("username");
            String email = registrationData.get("email");
            String password = registrationData.get("password");
            String phone = registrationData.getOrDefault("phone", null);

            var newUser = registrationService.register(username, email, password, phone);

            return ResponseEntity.status(201).body(Map.of(
                    "message", "Registration successful! Welcome to FoodExpress.",
                    "username", newUser.getUsername(),
                    "email", newUser.getEmail(),
                    "role", newUser.getRole().toString()
            ));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        }
    }
}
