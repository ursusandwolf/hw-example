package com.example.validation;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * Утилитарный класс для выполнения валидации объектов на основе пользовательских аннотаций.
 * Использует рефлексию для поиска и проверки аннотаций над полями.
 */
public class CustomValidator {

    // Регулярное выражение для базовой проверки формата email.
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[a-zA-Z0-9._%+-]+"
            + "@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");

    /**
     * Валидирует объект, проверяя все поля, помеченные пользовательскими аннотациями.
     *
     * @param object Объект для валидации.
     * @return Карта ошибок валидации, где ключ - имя поля, значение - сообщение об ошибке.
     * @throws RuntimeException если возникает ошибка доступа к полю.
     */
    public static Map<String, String> validate(Object object) {
        Map<String, String> errors = new HashMap<>();
        if (object == null) {
            return errors;
        }

        Field[] fields = object.getClass().getDeclaredFields();

        for (Field field : fields) {
            field.setAccessible(true);

            Object value;
            try {
                value = field.get(object);
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Ошибка доступа к полю: " + field.getName(), e);
            }

            if (field.isAnnotationPresent(NotNullValidation.class)) {
                if (value == null) {
                    NotNullValidation annotation = field.getAnnotation(NotNullValidation.class);
                    errors.put(field.getName(), annotation.message());
                }
            }

            if (field.isAnnotationPresent(EmailValidation.class)) {
                if (value != null) {
                    if (value instanceof String) {
                        String email = (String) value;
                        if (!EMAIL_PATTERN.matcher(email).matches()) {
                            EmailValidation annotation = field.getAnnotation(EmailValidation.class);
                            errors.put(field.getName(), annotation.message());
                        }
                    } else {
                        EmailValidation annotation = field.getAnnotation(EmailValidation.class);
                        errors.put(field.getName(), "Поле должно быть строкой.");
                    }
                }
            }
        }

        return errors;
    }
}
