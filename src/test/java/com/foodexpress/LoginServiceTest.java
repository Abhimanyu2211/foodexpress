package com.foodexpress;

import com.foodexpress.service.LoginService;
import com.foodexpress.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * LoginServiceTest - Unit tests for the Login module.
 *
 * Tests:
 * - Authentication with valid credentials
 * - Authentication with invalid credentials
 * - Token generation
 * - Token validation
 * - Logout functionality
 * - Input validation (null/empty username and password)
 *
 * @author Rahul (Login Module)
 */
class LoginServiceTest {

    private LoginService loginService;

    @BeforeEach
    void setUp() {
        loginService = new LoginService();
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException when username is null")
    void testAuthenticateWithNullUsername() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> loginService.authenticate(null, "ValidPass@123")
        );
        assertEquals("Username cannot be empty", exception.getMessage());
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException when username is blank")
    void testAuthenticateWithBlankUsername() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> loginService.authenticate("   ", "ValidPass@123")
        );
        assertEquals("Username cannot be empty", exception.getMessage());
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException when password is too short")
    void testAuthenticateWithShortPassword() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> loginService.authenticate("rahul", "abc")
        );
        assertEquals("Invalid password format", exception.getMessage());
    }

    @Test
    @DisplayName("Should return empty Optional for non-existent user")
    void testAuthenticateWithNonExistentUser() {
        Optional<User> result = loginService.authenticate("nonexistent", "ValidPass@123");
        assertTrue(result.isEmpty(), "Should return empty Optional for unknown user");
    }

    @Test
    @DisplayName("Should generate a non-null token for a valid user")
    void testGenerateToken() {
        User user = new User();
        user.setUsername("rahul");
        user.setEmail("rahul@foodexpress.com");

        String token = loginService.generateToken(user);

        assertNotNull(token, "Token should not be null");
        assertFalse(token.isEmpty(), "Token should not be empty");
        assertTrue(token.contains("rahul"), "Token should contain username");
    }

    @Test
    @DisplayName("Should validate a previously generated token")
    void testValidateToken() {
        User user = new User();
        user.setUsername("rahul_test");
        user.setEmail("rahul_test@test.com");

        String token = loginService.generateToken(user);
        String validatedUsername = loginService.validateToken(token);

        assertEquals("rahul_test", validatedUsername, "Validated username should match");
    }

    @Test
    @DisplayName("Should throw exception for invalid token")
    void testValidateInvalidToken() {
        assertThrows(RuntimeException.class,
            () -> loginService.validateToken("invalid.token.here"),
            "Should throw exception for invalid token"
        );
    }

    @Test
    @DisplayName("Should invalidate token after logout")
    void testLogout() {
        User user = new User();
        user.setUsername("logout_test_user");
        user.setEmail("logout@test.com");

        String token = loginService.generateToken(user);

        // Verify token is valid before logout
        String username = loginService.validateToken(token);
        assertEquals("logout_test_user", username);

        // Logout
        loginService.logout("logout_test_user");

        // Token should now be invalid
        assertThrows(RuntimeException.class,
            () -> loginService.validateToken(token),
            "Token should be invalid after logout"
        );
    }

    @Test
    @DisplayName("Should update lastLoginTime without exception")
    void testUpdateLastLoginTime() {
        User user = new User();
        user.setUsername("rahul");
        user.setEmail("rahul@test.com");

        assertDoesNotThrow(() -> loginService.updateLastLoginTime(user));
        assertNotNull(user.getLastLoginTime(), "lastLoginTime should be set after update");
    }
}
