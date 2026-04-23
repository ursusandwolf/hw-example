# Hibernate Validator Demo

Проект для демонстрации работы Hibernate Validator в Java-приложении с использованием Lombok и JUnit 5.

## Технологии
- Java 17
- Maven
- Hibernate Validator 8.0.1.Final
- Lombok (для автоматической генерации геттеров, сеттеров и конструкторов)
- JUnit 5 (для тестирования валидации)

## Структура проекта
- `src/main/java/com/example/User.java`: Модель данных с аннотациями валидации (`@NotBlank`, `@Size`, `@Email`, `@Min`, `@Max`, `@Pattern`).
- `src/main/java/com/example/App.java`: Пример ручного запуска валидации.
- `src/test/java/com/example/UserValidationTest.java`: Юнит-тесты для проверки различных сценариев валидации.

## Аннотации валидации в User.java
- `@NotBlank`: Поле не может быть пустым.
- `@Size(min = 3, max = 20)`: Длина строки должна быть от 3 до 20 символов.
- `@Email`: Проверка корректности формата email.
- `@Min(18)`: Минимальное значение возраста — 18 лет.
- `@Max(150)`: Максимальное значение возраста — 150 лет.
- `@Pattern`: Регулярное выражение для проверки номера телефона (10 цифр).

## Как запустить
1. **Сборка проекта:**
   ```bash
   mvn clean compile
   ```
2. **Запуск демонстрации:**
   ```bash
   mvn exec:java -Dexec.mainClass="com.example.App"
   ```
3. **Запуск тестов:**
   ```bash
   mvn test
   ```

## Настройка Git
Разработка велась в ветке `dev-hibernate-validator`.
Используется `.gitignore` для исключения файлов IDE и артефактов сборки.
