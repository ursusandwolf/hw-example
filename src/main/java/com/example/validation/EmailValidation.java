package com.example.validation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Пользовательская аннотация для проверки формата email-адреса.
 * Может быть применена к полям класса.
 */
@Retention(RetentionPolicy.RUNTIME) // Аннотация доступна во время выполнения.
@Target(ElementType.FIELD) // Аннотация может быть применена только к полям.
public @interface EmailValidation {

    /**
     * Сообщение об ошибке, которое будет возвращено, если валидация не пройдена.
     * @return Сообщение об ошибке.
     */
    String message() default "Некорректный формат email-адреса.";
}
