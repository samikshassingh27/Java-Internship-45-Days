# Day 4 – Task 1: Student Management System

**Internship Domain:** Java Development  
**Task Level:** Beginner  
**Technology:** Java, Spring Boot, Spring Data JPA, Hibernate, Maven, JUnit 5, Mockito  
**Submitted By:** Samiksha Santosh Singh

---

## 1. Project Overview

This project demonstrates the development of a Student Management REST API using Java 21 and Spring Boot. The application follows a layered architecture and provides CRUD (Create, Read, Update and Delete) operations for managing student records.

It implements service-layer validation, custom exceptions, centralized exception handling using `@RestControllerAdvice`, and automated unit testing using JUnit 5 and Mockito.

The project focuses on building a structured, maintainable and testable REST API application.

## 2. Technologies Used

- Java 21
- Spring Boot 3.5.7
- Spring Data JPA
- Hibernate ORM
- Maven
- JUnit 5
- Mockito
- Spring Boot Test
- REST API
- MySQL (if configured in the project)
- IntelliJ IDEA
- Postman

## 3. Project Structure

```text
Task1/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/internship/task1/
│   │   │       ├── StudentManagementApplication.java
│   │   │       │
│   │   │       ├── controller/
│   │   │       │   └── StudentController.java
│   │   │       │
│   │   │       ├── entity/
│   │   │       │   └── Student.java
│   │   │       │
│   │   │       ├── exception/
│   │   │       │   ├── DuplicateStudentException.java
│   │   │       │   ├── InvalidStudentException.java
│   │   │       │   └── StudentNotFoundException.java
│   │   │       │
│   │   │       ├── handler/
│   │   │       │   └── GlobalExceptionHandler.java
│   │   │       │
│   │   │       ├── repository/
│   │   │       │   └── StudentRepository.java
│   │   │       │
│   │   │       └── service/
│   │   │           └── StudentService.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       └── java/com/internship/task1/
│           └── service/
│               └── StudentServiceTest.java
│
├── README.md
└── pom.xml
```

## 4. Features Implemented

### Student Management

- Create a new student.
- Retrieve all students.
- Retrieve a student using their ID.
- Update existing student details.
- Delete a student record.

### Input Validation

- Student name cannot be empty.
- Email must have a valid format.
- Marks must be between 0 and 100.
- Duplicate email addresses are rejected during student creation.
- Invalid student information is handled appropriately.

### Custom Exception Handling

The application implements custom exceptions to handle different error scenarios:

- `StudentNotFoundException` – Handles requests for students that do not exist.
- `DuplicateStudentException` – Handles duplicate email addresses.
- `InvalidStudentException` – Handles invalid student information.

### Global Exception Handling

Centralized exception handling is implemented using `@RestControllerAdvice`.

It handles:

- Student not found errors.
- Duplicate student errors.
- Invalid student input.
- Unexpected application errors.

### Layered Architecture

The application follows a layered architecture:

1. **Controller Layer:** Handles incoming HTTP requests and API responses.
2. **Service Layer:** Contains business logic and validation.
3. **Repository Layer:** Manages database operations using Spring Data JPA.
4. **Entity Layer:** Represents student data.

## 5. REST API Endpoints

**Base URL:** `http://localhost:8080/api/students`

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/students` | Create a student |
| GET | `/api/students` | Retrieve all students |
| GET | `/api/students/{id}` | Retrieve student by ID |
| PUT | `/api/students/{id}` | Update student details |
| DELETE | `/api/students/{id}` | Delete a student |

### HTTP Status Codes

- `201 Created` – Student successfully created.
- `200 OK` – Request successfully completed.
- `204 No Content` – Student successfully deleted.
- `400 Bad Request` – Invalid student input.
- `404 Not Found` – Student does not exist.
- `409 Conflict` – Duplicate student email, if configured by the exception handler.

## 6. Sample JSON Request

**POST – Create Student**

```json
{
  "name": "Samiksha Singh",
  "email": "samiksha@example.com",
  "marks": 95.5
}
```

## 7. Automated Testing

Automated unit tests are implemented using JUnit 5 and Mockito to verify the service-layer functionality.

### Test Scenarios

The service test suite covers the following scenarios:

1. Successfully create a student.
2. Retrieve all students.
3. Retrieve a student by ID.
4. Handle student not found.
5. Successfully update student details.
6. Successfully delete a student.
7. Reject duplicate email addresses.
8. Validate student information.
9. Handle invalid student operations.

### Run Tests

Execute the following Maven command:

```bash
mvn clean test
```

**Test Result:** 9 tests passed successfully.

Mockito is used to mock repository dependencies and test the service layer independently.

## 8. How to Run the Application

1. Clone or download the project.
2. Open the project in IntelliJ IDEA.
3. Ensure Java 21 and Maven are configured.
4. Configure database credentials in `src/main/resources/application.properties`, if required.
5. Load Maven dependencies.
6. Open the terminal in the project directory.
7. Execute the following command:

```bash
mvn clean test
```

8. Start the Spring Boot application:

```bash
mvn spring-boot:run
```

The application runs at:

`http://localhost:8080`

API endpoints can be tested using Postman.

## 9. Learning Outcomes

Through this task, I learned:

- How to develop REST APIs using Spring Boot.
- How to implement CRUD operations.
- How to structure applications using layered architecture.
- How to work with Spring Data JPA.
- How to implement service-layer business logic.
- How to validate student information.
- How to create and handle custom exceptions.
- How to implement centralized exception handling using `@RestControllerAdvice`.
- How to write unit tests using JUnit 5 and Mockito.
- How to test REST API operations using Postman.

## 10. Conclusion

This project strengthened my understanding of Java application development using Spring Boot. It provided practical experience in implementing RESTful CRUD operations, layered architecture, input validation, custom exception handling and automated unit testing.

Successfully completing this task helped me improve my backend development and problem-solving skills as part of my Java Development Internship at TEN.