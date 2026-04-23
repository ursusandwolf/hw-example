package com.example;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class UserValidationTest {

    private static Validator validator;

    @BeforeAll
    public static void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    public void testValidUser() {
        User user = User.builder()
                .username("JohnDoe")
                .email("john@example.com")
                .age(25)
                .phoneNumber("1234567890")
                .build();

        Set<ConstraintViolation<User>> violations = validator.validate(user);
        assertTrue(violations.isEmpty(), "User should be valid");
    }

    @Test
    public void testInvalidUsername() {
        User user = User.builder()
                .username("ab") // too short
                .email("john@example.com")
                .age(25)
                .phoneNumber("1234567890")
                .build();

        Set<ConstraintViolation<User>> violations = validator.validate(user);
        assertEquals(1, violations.size());
        assertEquals("Username must be between 3 and 20 characters", violations.iterator().next().getMessage());
    }

    @Test
    public void testInvalidEmail() {
        User user = User.builder()
                .username("JohnDoe")
                .email("invalid-email")
                .age(25)
                .phoneNumber("1234567890")
                .build();

        Set<ConstraintViolation<User>> violations = validator.validate(user);
        assertEquals(1, violations.size());
        assertEquals("Email should be valid", violations.iterator().next().getMessage());
    }

    @Test
    public void testInvalidAge() {
        User user = User.builder()
                .username("JohnDoe")
                .email("john@example.com")
                .age(17) // too young
                .phoneNumber("1234567890")
                .build();

        Set<ConstraintViolation<User>> violations = validator.validate(user);
        assertEquals(1, violations.size());
        assertEquals("Age must be at least 18", violations.iterator().next().getMessage());
    }

    @Test
    public void testInvalidPhoneNumber() {
        User user = User.builder()
                .username("JohnDoe")
                .email("john@example.com")
                .age(25)
                .phoneNumber("123") // too short, should be 10 digits
                .build();

        Set<ConstraintViolation<User>> violations = validator.validate(user);
        assertEquals(1, violations.size());
        assertEquals("Phone number must be exactly 10 digits", violations.iterator().next().getMessage());
    }
}
