package com.example.validation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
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
    // Исправлена ошибка: обратный слеш перед точкой в регулярном выражении должен быть экранирован двойным обратным слешем в строке Java.
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9"
            + ".-]+\\.[a-zA-Z]{2,}$");

    /**
     * Валидирует объект, проверяя все поля, помеченные пользовательскими аннотациями валидации.
     *
     * @param object Объект для валидации.
     * @return Карта ошибок валидации, где ключ - имя поля, значение - сообщение об ошибке.
     *         Возвращает пустую карту, если объект валиден.
     * @throws RuntimeException если возникает ошибка доступа к полю.
     */
    public static Map<String, String> validate(Object object) {
        Map<String, String> errors = new HashMap<>();
        if (object == null) {
            // Можно добавить ошибку, если сам объект null, или проигнорировать,
            // в зависимости от требований. Здесь игнорируем.
            return errors;
        }

        // Получаем все объявленные поля объекта (включая private, protected, public).
        // protected, private поля нужно будет сделать доступными для чтения.
        Field[] fields = object.getClass().getDeclaredFields();

        for (Field field : fields) {
            // Делаем поле доступным для чтения, даже если оно private.
            // Это важно для доступа к полям, объявленным как private.
            field.setAccessible(true);

            Object value;
            try {
                value = field.get(object); // Получаем значение поля.
            } catch (IllegalAccessException e) {
                // В реальном приложении здесь может быть более детальная обработка ошибок,
                // например, логирование или бросок кастомного исключения.
                throw new RuntimeException("Ошибка доступа к полю: " + field.getName(), e);
            }

            // Проверяем наличие аннотации @NotNullValidation
            if (field.isAnnotationPresent(NotNullValidation.class)) {
                if (value == null) {
                    // Если поле null, получаем сообщение из аннотации и добавляем в ошибки.
                    NotNullValidation annotation = field.getAnnotation(NotNullValidation.class);
                    errors.put(field.getName(), annotation.message());
                }
            }

            // Проверяем наличие аннотации @EmailValidation
            if (field.isAnnotationPresent(EmailValidation.class)) {
                // Если поле не null, проводим проверку на соответствие формату email.
                if (value != null) {
                    if (value instanceof String) {
                        String email = (String) value;
                        // Используем регулярное выражение для проверки формата email.
                        if (!EMAIL_PATTERN.matcher(email).matches()) {
                            EmailValidation annotation = field.getAnnotation(EmailValidation.class);
                            errors.put(field.getName(), annotation.message());
                        }
                    } else {
                        // Если поле помечено как email, но имеет не строковый тип.
                        EmailValidation annotation = field.getAnnotation(EmailValidation.class);
                        errors.put(field.getName(), "Поле должно быть строкой для проверки email.");
                    }
                } else {
                    // Если поле null, и оно помечено @EmailValidation, но НЕ @NotNullValidation,
                    // то это не считается ошибкой валидации email (оно просто null).
                    // Если бы оно было помечено и @NotNullValidation, то ошибка "null" уже была бы добавлена.
                }
            }
            // Здесь можно добавить проверки для других кастомных аннотаций валидации,
            // например, @RangeValidation, @SizeValidation и т.д.
        }

        return errors;
    }
}
