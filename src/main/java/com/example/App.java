package com.example;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import java.util.Set;

public class App {
    public static void main(String[] args) {
        // Create validator
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Validator validator = factory.getValidator();

        // Create an invalid user
        User user = new User("ab", "invalid-email", 17, "123");

        // Validate
        Set<ConstraintViolation<User>> violations = validator.validate(user);

        // Display results
        if (violations.isEmpty()) {
            System.out.println("User is valid!");
        } else {
            System.out.println("Validation failed with " + violations.size() + " errors:");
            for (ConstraintViolation<User> violation : violations) {
                System.out.println("- " + violation.getPropertyPath() + ": " + violation.getMessage());
            }
        }
        
        // Create a valid user
        User validUser = new User("JohnDoe", "john@example.com", 25, "1234567890");
        Set<ConstraintViolation<User>> validViolations = validator.validate(validUser);
        
        if (validViolations.isEmpty()) {
            System.out.println("JohnDoe is valid!"); // Corrected: single-line string literal
        }
    }
}
