package com.example;

import com.example.validation.CustomValidator;
import org.junit.jupiter.api.Test;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the CustomValidator using CustomValidationUser.
 */
public class CustomUserValidationTest {

    @Test
    void testValidUser() {
        CustomValidationUser user = new CustomValidationUser("Alice", "alice@example.com", 30, "1234567890");
        Map<String, String> errors = CustomValidator.validate(user);
        assertTrue(errors.isEmpty(), "Valid user should have no validation errors.");
    }

    @Test
    void testInvalidUserWithNullsAndBadEmail() {
        CustomValidationUser user = new CustomValidationUser(null, "bob-invalid-email", null, "123");
        Map<String, String> errors = CustomValidator.validate(user);
        assertFalse(errors.isEmpty(), "Invalid user should have validation errors.");
        assertEquals("Username is required.", errors.get("username"));
        assertEquals("Invalid email format.", errors.get("email"));
        assertEquals("Age is required.", errors.get("age"));
    }

    @Test
    void testUserWithInvalidEmailFormat() {
        CustomValidationUser user = new CustomValidationUser("Charlie", "charlie", 25, "0987654321");
        Map<String, String> errors = CustomValidator.validate(user);
        assertFalse(errors.isEmpty(), "User with invalid email format should have errors.");
        assertEquals("Invalid email format.", errors.get("email"));
    }

    @Test
    void testUserWithNullEmailAndAge() {
        CustomValidationUser user = new CustomValidationUser("David", null, null, "1122334455");
        Map<String, String> errors = CustomValidator.validate(user);
        assertFalse(errors.isEmpty(), "User with null email and age should have errors.");
        assertEquals("Email is required.", errors.get("email"));
        assertEquals("Age is required.", errors.get("age"));
    }
}
