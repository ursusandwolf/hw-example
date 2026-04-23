package com.example.validation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Пользовательская аннотация для проверки, что поле не является null.
 * Может быть применена к полям класса.
 */
@Retention(RetentionPolicy.RUNTIME) // Аннотация будет доступна во время выполнения (через рефлексию).
@Target(ElementType.FIELD)       // Аннотация может быть применена только к полям класса.
public @interface NotNullValidation {

    /**
     * Сообщение об ошибке, которое будет возвращено, если валидация не пройдена.
     * @return Сообщение об ошибке.
     */
    String message() default "Поле не может быть null.";
}
