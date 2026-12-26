# Learning Platform - Образовательная платформа

REST API для управления онлайн-курсами на Spring Boot.

## Описание

Платформа позволяет:
- Управлять пользователями (студенты, преподаватели, администраторы)
- Создавать курсы с модулями и уроками
- Записывать студентов на курсы
- Создавать задания и принимать решения
- Проводить тестирование с автоматической проверкой
- Оставлять отзывы о курсах
- Организовывать курсы по категориям и тегам

## Технологии

- Java 17
- Spring Boot 3.2.5
- Spring Data JPA (Hibernate)
- PostgreSQL 17
- Maven 3.10.3
- Lombok
- Swagger UI (springdoc-openapi)

## Структура проекта

src/main/java/ru/learning/platform/
- entity/          (16 сущностей JPA)
- enums/           (Role, EnrollmentStatus, QuestionType)
- repository/      (15 репозиториев Spring Data JPA)
- service/         (10 сервисов с бизнес-логикой)
- controller/      (10 REST контроллеров)
- PlatformApplication.java

## Запуск проекта

### Требования
- JDK 17
- Maven 3.10.3
- PostgreSQL 17

### 1. Настройка базы данных
В psql выполнить:
CREATE DATABASE learning_platform;

### 2. Конфигурация приложения
Файл src/main/resources/application.yml:
spring:
datasource:
url: jdbc:postgresql://localhost:5432/learning_platform
username: postgres
password: ${DB_PASSWORD:postgres}

### 3. Сборка и запуск
mvn clean install
mvn spring-boot:run

Приложение запустится на порту 8080.

## API Documentation

Swagger UI: http://localhost:8080/swagger-ui.html

## Основные API Endpoints

### Пользователи
- POST /api/users - создание пользователя
- GET /api/users/{id} - получение пользователя
- GET /api/users - список всех пользователей
- GET /api/users/role/{role} - пользователи по роли

### Курсы
- POST /api/courses - создание курса
- GET /api/courses/{id} - получение курса
- GET /api/courses/{id}/modules - курс с модулями (решение ленивой загрузки)
- POST /api/courses/{courseId}/modules - добавление модуля

### Записи на курсы
- POST /api/enrollments/enroll?studentId={id}&courseId={id} - запись студента
- POST /api/enrollments/{studentId}/{courseId}/drop - отчисление
- POST /api/enrollments/{studentId}/{courseId}/complete - завершение курса

### Задания и решения
- POST /api/assignments/lesson/{lessonId} - создание задания
- GET /api/assignments/{id}/submissions - задание с решениями
- POST /api/submissions/submit?studentId={id}&assignmentId={id} - отправка решения
- PUT /api/submissions/{id}/grade - выставление оценки

### Тесты
- POST /api/quizzes/module/{moduleId} - создание теста
- GET /api/quizzes/{id}/full - тест с вопросами и вариантами
- POST /api/quizzes/{quizId}/take - прохождение теста

### Отзывы и теги
- POST /api/reviews - создание отзыва
- POST /api/tags - создание тега
- POST /api/tags/course/{courseId}/tag/{tagId} - привязка тега к курсу

## Решение проблемы ленивой загрузки

### Проблема
При обращении к коллекции связанных сущностей (например, course.getModules()) вне транзакции возникает LazyInitializationException.

### Решение

1. JPQL с JOIN FETCH в репозиториях:
   @Query("SELECT c FROM Course c LEFT JOIN FETCH c.modules WHERE c.id = :id")
   Course findCourseWithModules(@Param("id") Long id);

2. @Transactional в сервисах:
   @Service
   @Transactional(readOnly = true)
   public class CourseService { ... }

3. Отдельные endpoints для данных с подгрузкой:
- /api/courses/{id} - курс без модулей (быстрый запрос)
- /api/courses/{id}/modules - курс с модулями (полные данные)

4. @JsonIgnore для предотвращения циклической сериализации:
   @ManyToOne(fetch = FetchType.LAZY)
   @JoinColumn(name = "course_id", nullable = false)
   @JsonIgnore
   private Course course;

## Модель данных

### Сущности (16)
1. User - пользователь системы
2. Profile - расширенный профиль
3. Category - категория курса
4. Course - учебный курс
5. Enrollment - запись студента на курс
6. Module - модуль курса
7. Lesson - урок
8. Assignment - задание
9. Submission - решение задания
10. Quiz - тест
11. Question - вопрос теста
12. AnswerOption - вариант ответа
13. QuizSubmission - результат теста
14. CourseReview - отзыв о курсе
15. Tag - тег
16. CourseTag - связка курс-тег

### Связи
- 1-1: User <-> Profile, Module <-> Quiz
- 1-M: Course -> Module -> Lesson -> Assignment -> Submission
- M-M: User <-> Course (через Enrollment), Course <-> Tag (через CourseTag)
