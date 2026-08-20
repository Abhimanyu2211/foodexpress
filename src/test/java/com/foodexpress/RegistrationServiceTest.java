package com.foodexpress;

import com.foodexpress.service.RegistrationService;
import com.foodexpress.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * RegistrationServiceTest - Unit tests for user registration.
 *
 * @author Priya (User Registration Module)
 */
class RegistrationServiceTest {

    private RegistrationService registrationService;

    @BeforeEach
    void setUp() {
        registrationService = new RegistrationService();
    }

    @Test
    @DisplayName("Should register user with valid inputs successfully")
    void testSuccessfulRegistration() {
        User user = registrationService.register(
            "priya_test", "priya@test.com", "Secure@Pass123", "9876543210"
        );
        assertNotNull(user);
        assertEquals("priya_test", user.getUsername());
        assertEquals("priya@test.com", user.getEmail());
        assertEquals(User.Role.CUSTOMER, user.getRole());
        assertTrue(user.isActive());
    }

    @Test
    @DisplayName("Should reject registration with invalid email format")
    void testRegistrationWithInvalidEmail() {
        assertThrows(IllegalArgumentException.class,
            () -> registrationService.register("priya", "not-an-email", "Secure@Pass123", null)
        );
    }

    @Test
    @DisplayName("Should reject registration with weak password")
    void testRegistrationWithWeakPassword() {
        assertThrows(IllegalArgumentException.class,
            () -> registrationService.register("priya", "priya@test.com", "password", null)
        );
    }

    @Test
    @DisplayName("Should reject registration with null username")
    void testRegistrationWithNullUsername() {
        assertThrows(IllegalArgumentException.class,
            () -> registrationService.register(null, "priya@test.com", "Secure@Pass123", null)
        );
    }

    @Test
    @DisplayName("Should reject username shorter than 3 characters")
    void testRegistrationWithShortUsername() {
        assertThrows(IllegalArgumentException.class,
            () -> registrationService.register("ab", "priya@test.com", "Secure@Pass123", null)
        );
    }

    @Test
    @DisplayName("Password should be hashed, not stored as plaintext")
    void testPasswordIsHashed() {
        String plainPassword = "Secure@Pass123";
        User user = registrationService.register("hash_test", "hash@test.com", plainPassword, null);
        assertNotEquals(plainPassword, user.getPassword(), "Password should be hashed, not plaintext");
    }

    @Test
    @DisplayName("Should allow registration without optional phone number")
    void testRegistrationWithoutPhone() {
        User user = registrationService.register("nophone", "nophone@test.com", "Secure@Pass123", null);
        assertNotNull(user);
        assertNull(user.getPhone());
    }
}
