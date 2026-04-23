package com.example;

import com.example.validation.EmailValidation;
import com.example.validation.NotNullValidation;
import lombok.Data;

/**
 * User class specifically annotated for custom validation using Lombok.
 * This class is separate to avoid conflicts with Jakarta/Spring annotations.
 * Lombok's @Data annotation will generate getters, setters, toString, equals, and hashCode.
 */
@Data
public class CustomValidationUser {

    @NotNullValidation(message = "Username is required.")
    private String username;

    @NotNullValidation(message = "Email is required.")
    @EmailValidation(message = "Invalid email format.")
    private String email;

    // Using Integer to allow null check demonstration
    @NotNullValidation(message = "Age is required.")
    private Integer age;

    private String phoneNumber; // No custom annotation for this example

    public CustomValidationUser(String username, String email, Integer age, String phoneNumber) {
        this.username = username;
        this.email = email;
        this.age = age;
        this.phoneNumber = phoneNumber;
    }
}
