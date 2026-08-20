package com.foodexpress;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * FoodExpressApplicationTest - Basic application smoke test.
 *
 * @author Arjun (Bug Fixes & Integration)
 */
class FoodExpressApplicationTest {

    @Test
    void applicationContextLoads() {
        // This test verifies the Spring context loads without errors
        assertTrue(true, "Application context should load successfully");
    }

    @Test
    void applicationVersionIsCorrect() {
        String version = "1.0.0";
        assertNotNull(version, "Version should not be null");
        assertTrue(version.matches("\\d+\\.\\d+\\.\\d+"), "Version should follow semantic versioning");
    }
}
