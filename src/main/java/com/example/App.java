package com.example;

import com.example.validation.CustomValidator; // Импортируем наш кастомный валидатор
import java.util.Map;

/**
 * Основной класс приложения для демонстрации работы кастомной валидации.
 * Использует CustomValidator вместо стандартного Jakarta Validator.
 */
public class App {

    public static void main(String[] args) {
        System.out.println("--- Демонстрация кастомной валидации ---");

        // Пример 1: Валидный пользователь
        User validUser = new User("Alice", "alice@example.com", 30, "1234567890");
        System.out.println("Проверка валидного пользователя: " + validUser);
        Map<String, String> errors1 = CustomValidator.validate(validUser);
        if (errors1.isEmpty()) {
            System.out.println("Валидный пользователь: Ошибок нет.");
        } else {
            System.out.println("Валидный пользователь: Ошибки валидации:");
            errors1.forEach((field, message) -> System.out.println("  - " + field + ": " + message));
        }
        System.out.println("--------------------------------");

        // Пример 2: Пользователь с ошибками (null username, invalid email, null age)
        // age = null для демонстрации @NotNullValidation на Integer.
        User invalidUser = new User("ab", "bob-invalid-email", null, "123");
        System.out.println("Проверка невалидного пользователя: " + invalidUser);
        Map<String, String> errors2 = CustomValidator.validate(invalidUser);
        if (errors2.isEmpty()) {
            System.out.println("Невалидный пользователь: Ошибок нет.");
        } else {
            System.out.println("Невалидный пользователь: Ошибки валидации:");
            errors2.forEach((field, message) -> System.out.println("  - " + field + ": " + message));
        }
        System.out.println("--------------------------------");

        // Пример 3: Пользователь с ошибкой email, но не null
        User invalidEmailUser = new User("Charlie", "charlie", 25, "0987654321");
        System.out.println("Проверка пользователя с некорректным email: " + invalidEmailUser);
        Map<String, String> errors3 = CustomValidator.validate(invalidEmailUser);
        if (errors3.isEmpty()) {
            System.out.println("Пользователь с некорректным email: Ошибок нет.");
        } else {
            System.out.println("Пользователь с некорректным email: Ошибки валидации:");
            errors3.forEach((field, message) -> System.out.println("  - " + field + ": " + message));
        }
        System.out.println("--------------------------------");
    }
}
