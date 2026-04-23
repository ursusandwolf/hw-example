package com.example;

import com.example.validation.CustomValidator;
import java.util.Map;

/**
 * Demo class to showcase the custom validation system.
 */
public class CustomValidationDemo {

    public static void main(String[] args) {
        System.out.println("--- Demonstrating Custom Validation ---");

        // Example 1: Valid user for custom validation
        CustomValidationUser validUser = new CustomValidationUser(
                "Alice", "alice@example.com", 30, "1234567890");
        System.out.println("Validating: " + validUser);
        Map<String, String> errors1 = CustomValidator.validate(validUser);
        if (errors1.isEmpty()) {
            System.out.println("Result: Valid user - No errors.");
        } else {
            System.out.println("Result: Valid user - Validation errors:");
            errors1.forEach((field, message) -> System.out.println("  - " + field + ": "
                    + message));
        }
        System.out.println("---------------------------------------");

        // Example 2: Invalid user for custom validation
        // null username, invalid email, null age
        CustomValidationUser invalidUser = new CustomValidationUser(
                "Bob", "bob-invalid-email", null, "123");
        System.out.println("Validating: " + invalidUser);
        Map<String, String> errors2 = CustomValidator.validate(invalidUser);
        if (errors2.isEmpty()) {
            System.out.println("Result: Invalid user - No errors.");
        } else {
            System.out.println("Result: Invalid user - Validation errors:");
            errors2.forEach((field, message) -> System.out.println("  - " + field + ": "
                    + message));
        }
        System.out.println("---------------------------------------");

        // Example 3: User with invalid email format but non-null fields
        CustomValidationUser invalidEmailUser = new CustomValidationUser(
                "Charlie", "charlie", 25, "0987654321");
        System.out.println("Validating: " + invalidEmailUser);
        Map<String, String> errors3 = CustomValidator.validate(invalidEmailUser);
        if (errors3.isEmpty()) {
            System.out.println("Result: Invalid email user - No errors.");
        } else {
            System.out.println("Result: Invalid email user - Validation errors:");
            errors3.forEach((field, message) -> System.out.println("  - " + field + ": "
                    + message));
        }
        System.out.println("---------------------------------------");
    }
}
