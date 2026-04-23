package com.example;

import com.example.validation.EmailValidation;
import com.example.validation.NotNullValidation;

/**
 * Пример класса пользователя с аннотациями кастомной валидации.
 * Аннотации @NotNullValidation и @EmailValidation применяются к полям для декларации правил валидации.
 * Удалены Spring/Jakarta Validation аннотации для демонстрации только кастомной системы.
 * Поле age изменено на Integer для возможности проверки на null.
 */
public class User {

    @NotNullValidation(message = "Имя пользователя обязательно для заполнения.")
    private String username;

    @NotNullValidation(message = "Email является обязательным полем.")
    @EmailValidation
    private String email;

    // Поле age теперь Integer, чтобы можно было протестировать @NotNullValidation.
    @NotNullValidation(message = "Возраст не может быть пустым.")
    private Integer age;

    private String phoneNumber; // Оставлено без кастомных аннотаций для простоты примера.


    /**
     * Конструктор для создания объекта User.
     * @param username Имя пользователя.
     * @param email Email пользователя.
     * @param age Возраст пользователя.
     * @param phoneNumber Номер телефона пользователя.
     */
    public User(String username, String email, Integer age, String phoneNumber) {
        this.username = username;
        this.email = email;
        this.age = age;
        this.phoneNumber = phoneNumber;
    }

    // Геттеры
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public Integer getAge() { return age; } // Возвращает Integer
    public String getPhoneNumber() { return phoneNumber; }
}
