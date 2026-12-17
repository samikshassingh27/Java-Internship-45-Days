# Day 3 – Task 2: Global Error Handlers

**Internship Domain:** Java Development  
**Task Level:** Level 3 – Beginner  
**Technology:** Java, Spring Boot, REST API, SLF4J, Logback, JUnit 5  
**Submitted By:** Samiksha Santosh Singh

---

## 1. Project Overview

This project demonstrates centralized exception handling in a Spring Boot REST API using `@RestControllerAdvice`. The application implements custom exception classes, structured JSON error responses, input validation and application logging using SLF4J and Logback.

The project handles different types of application errors, including resource not found exceptions, invalid requests, validation failures, malformed request bodies and unexpected server errors.

It also includes automated tests using JUnit 5, Spring Boot Test and MockMvc to verify the main exception-handling scenarios.

## 2. Technologies Used

- Java 21
- Spring Boot 3.5.7
- Spring Web
- Spring Boot Validation
- SLF4J
- Logback
- Maven
- JUnit 5
- Mockito
- Spring Boot Test
- MockMvc
- IntelliJ IDEA
- Postman

## 3. Project Structure

```text
day3-global-error-handlers/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/internship/day3/task2/
│   │   │       ├── GlobalErrorHandlersApplication.java
│   │   │       │
│   │   │       ├── controller/
│   │   │       │   └── ErrorDemoController.java
│   │   │       │
│   │   │       ├── exception/
│   │   │       │   ├── ResourceNotFoundException.java
│   │   │       │   ├── InvalidRequestException.java
│   │   │       │   └── GlobalExceptionHandler.java
│   │   │       │
│   │   │       └── response/
│   │   │           └── ApiError.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       └── java/com/internship/day3/task2/
│           └── GlobalExceptionHandlerTest.java
│
├── logs/
├── README.md
└── pom.xml
```

## 4. Features Implemented

### Global Exception Handling

- Centralized exception handling using `@RestControllerAdvice`.
- Custom exception handling methods using `@ExceptionHandler`.
- Consistent JSON error responses.
- Appropriate HTTP status codes for different errors.

### Custom Exceptions

The application implements:

- `ResourceNotFoundException` – Handles requests for unavailable resources.
- `InvalidRequestException` – Handles invalid client requests.

### Error Response Structure

The application uses a custom `ApiError` class containing:

- Timestamp of the error.
- HTTP status code.
- HTTP error description.
- Detailed error message.
- Request path.

### Input Validation

Input validation is implemented using Jakarta Bean Validation.

- Name cannot be blank.
- ID must be at least 1.
- Invalid request bodies are handled.
- Invalid parameter types are handled.

### Exception Scenarios Handled

The global exception handler handles:

1. Resource not found – HTTP 404.
2. Invalid request – HTTP 400.
3. Validation errors – HTTP 400.
4. Constraint violations – HTTP 400.
5. Invalid parameter types – HTTP 400.
6. Malformed request bodies – HTTP 400.
7. Unexpected application errors – HTTP 500.

### Logging

- SLF4J is used for application logging.
- Logback is used as the logging implementation.
- Warning logs are generated for client-side errors.
- Error logs are generated for unexpected server errors.
- Application logs are written to `logs/application.log`.

## 5. REST API Endpoints

**Base URL:** `http://localhost:8081/api/demo`

| HTTP Method | Endpoint | Description | Expected Status |
|---|---|---|---|
| GET | `/success` | Verify application response | 200 OK |
| GET | `/not-found` | Demonstrate resource not found | 404 Not Found |
| GET | `/invalid` | Demonstrate invalid request | 400 Bad Request |
| GET | `/validate/{id}` | Validate ID parameter | 200 / 400 |
| POST | `/validate` | Validate request body | 200 / 400 |
| GET | `/server-error` | Simulate internal server error | 500 Internal Server Error |

## 6. Sample JSON Error Response

**Example: Resource Not Found**

HTTP Status: `404 Not Found`

```json
{
  "timestamp": "2026-12-17T13:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Requested resource was not found",
  "path": "/api/demo/not-found"
}
```

The timestamp represents the actual time when the error response is generated.

## 7. Sample JSON Request

**POST:** `/api/demo/validate`

Valid Request:

```json
{
  "name": "Samiksha"
}
```

Expected Response:

```text
Hello, Samiksha!
```

Invalid Request:

```json
{
  "name": ""
}
```

Expected Status: `400 Bad Request`

## 8. Automated Testing

Automated tests are implemented using JUnit 5, Spring Boot Test and MockMvc.

### Test Cases Implemented

1. Verify successful API response.
2. Verify resource not found exception.
3. Verify invalid request exception.
4. Verify invalid ID validation.
5. Verify valid ID response.
6. Verify blank name validation.
7. Verify valid name submission.
8. Verify internal server error handling.

### Run Tests

Execute the following Maven command:

```bash
mvn clean test
```

The test suite contains 8 automated test cases covering successful requests, custom exceptions, validation failures and internal server errors.

## 9. How to Run the Application

1. Open the project in IntelliJ IDEA.
2. Ensure Java 21 and Maven are configured.
3. Load the Maven dependencies.
4. Open the project terminal.
5. Execute the following command to run the tests:

```bash
mvn clean test
```

6. Start the Spring Boot application:

```bash
mvn spring-boot:run
```

7. Verify the application using Postman or a web browser.

The application runs at:

`http://localhost:8081`

## 10. Learning Outcomes

Through this task, I learned:

- How centralized exception handling works in Spring Boot.
- How to implement `@RestControllerAdvice`.
- How to create and handle custom runtime exceptions.
- How to use `@ExceptionHandler` for different exception types.
- How to generate structured JSON error responses.
- How to implement input validation using Jakarta Bean Validation.
- How to use SLF4J and Logback for application logging.
- How to handle different HTTP error status codes.
- How to write automated exception-handling tests using JUnit 5 and MockMvc.

## 11. Conclusion

This project helped me understand the practical implementation of centralized exception handling in Spring Boot applications. It strengthened my knowledge of custom exceptions, REST API error responses, input validation, application logging and automated testing.

Through this task, I learned how to make REST APIs more reliable, maintainable and easier to debug by implementing a centralized error-handling mechanism as part of my Java Development Internship at TEN.