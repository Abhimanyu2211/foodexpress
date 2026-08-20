package com.foodexpress.controller;

import com.foodexpress.service.LoginService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

/**
 * LoginController - REST API endpoints for user authentication.
 *
 * Endpoints:
 * POST /api/auth/login    - Authenticate and get JWT token
 * POST /api/auth/logout   - Invalidate user session
 * GET  /api/auth/validate - Validate an existing token
 *
 * @author Rahul (Login Module)
 * @version 1.0
 */
@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class LoginController {

    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    /**
     * Authenticates a user and returns a JWT token.
     *
     * @param credentials map containing "username" and "password"
     * @return JWT token if credentials are valid, 401 otherwise
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");

        if (username == null || password == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Username and password are required"));
        }

        return loginService.authenticate(username, password)
                .map(user -> {
                    String token = loginService.generateToken(user);
                    loginService.updateLastLoginTime(user);
                    return ResponseEntity.ok(Map.of(
                            "token", token,
                            "username", user.getUsername(),
                            "role", user.getRole().toString(),
                            "message", "Login successful"
                    ));
                })
                .orElse(ResponseEntity.status(401)
                        .body(Map.of("error", "Invalid username or password")));
    }

    /**
     * Logs out the authenticated user by invalidating their token.
     *
     * @param token the Authorization header (Bearer token)
     * @return success message
     */
    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestHeader("Authorization") String token) {
        String jwtToken = token.replace("Bearer ", "");
        String username = loginService.validateToken(jwtToken);
        loginService.logout(username);
        return ResponseEntity.ok(Map.of("message", "Logged out successfully"));
    }

    /**
     * Validates a JWT token.
     *
     * @param token the token to validate
     * @return username associated with the token if valid
     */
    @GetMapping("/validate")
    public ResponseEntity<?> validateToken(@RequestParam String token) {
        try {
            String username = loginService.validateToken(token);
            return ResponseEntity.ok(Map.of("valid", true, "username", username));
        } catch (RuntimeException e) {
            return ResponseEntity.status(401).body(Map.of("valid", false, "error", e.getMessage()));
        }
    }
}
