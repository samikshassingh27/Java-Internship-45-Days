# Day 4 – Task 1: JUnit Test Suites and Mockito

**Internship Domain:** Java Development  
**Task Level:** Level 3 – Beginner  
**Technology:** Java, JUnit 5, Mockito, Spring Boot, Maven  
**Submitted By:** Samiksha Santosh Singh

---

## 1. Project Overview

This project demonstrates unit testing in Java using JUnit 5 and Mockito. The application implements a Student Management System with service-layer operations for creating, retrieving, updating and deleting student records.

Mockito is used to create mock objects of the StudentRepository, allowing the service layer to be tested independently without requiring an actual database connection.

The project includes automated test cases covering successful operations, invalid inputs, duplicate email validation, exception handling and student search functionality.

A JUnit test suite is also implemented to organize and execute the automated test cases.

## 2. Technologies Used

- Java 21
- Spring Boot 3.5.7
- Spring Data JPA
- Maven
- JUnit 5
- Mockito
- JUnit Platform Suite
- IntelliJ IDEA

## 3. Project Structure

```text
Task1-JUnit-Mockito/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/internship/day4/task1/
│   │           ├── entity/
│   │           │   └── Student.java
│   │           │
│   │           ├── exception/
│   │           │   └── StudentNotFoundException.java
│   │           │
│   │           ├── repository/
│   │           │   └── StudentRepository.java
│   │           │
│   │           └── service/
│   │               └── StudentService.java
│   │
│   └── test/
│       └── java/
│           └── com/internship/day4/task1/
│               ├── service/
│               │   └── StudentServiceTest.java
│               │
│               └── StudentTestSuite.java
│
├── target/
├── README.md
└── pom.xml
```

## 4. Features Implemented

### Student Management Operations

- Create new student records.
- Retrieve all students.
- Retrieve students using their ID.
- Update existing student details.
- Delete student records.

### Input Validation

- Student details cannot be null.
- Email addresses must be valid.
- Duplicate email addresses are rejected.
- Student marks must be within the valid range.
- Student IDs must be valid.
- Department search input cannot be empty.

### Additional Functionalities

- Search students by department.
- Retrieve students based on minimum marks.
- Calculate average marks by department.
- Handle student-not-found exceptions.
- Prevent invalid operations using exception handling.

## 5. Unit Testing with JUnit 5 and Mockito

JUnit 5 is used to write and execute automated unit tests.

Mockito is used to mock the StudentRepository dependency so that StudentService can be tested independently.

The following Mockito annotations are used:

- `@ExtendWith(MockitoExtension.class)` – Enables Mockito support in JUnit 5.
- `@Mock` – Creates a mock repository.
- `@InjectMocks` – Injects the mock dependency into StudentService.
- `@BeforeEach` – Initializes test data before every test.

Mockito methods such as `when()`, `thenReturn()`, `verify()` and `assertThrows()` are used to configure and verify test behaviour.

## 6. Test Cases Implemented

The project contains 23 automated test methods covering:

1. Successful student creation.
2. Student creation with duplicate email.
3. Student creation with null details.
4. Student creation with invalid email.
5. Student creation with invalid marks.
6. Retrieving all students.
7. Retrieving students when the list is empty.
8. Retrieving a student successfully by ID.
9. Handling a student ID that does not exist.
10. Handling an invalid student ID.
11. Successfully updating student details.
12. Updating with a duplicate email.
13. Updating a student who does not exist.
14. Updating student details without changing the email.
15. Successfully deleting a student.
16. Handling deletion of a nonexistent student.
17. Searching students by department.
18. Handling empty department search input.
19. Searching students by minimum marks.
20. Handling invalid minimum marks.
21. Handling negative minimum marks.
22. Calculating average marks by department.
23. Handling departments without students.

## 7. JUnit Test Suite

A separate `StudentTestSuite.java` class is implemented using JUnit Platform Suite annotations.

The test suite helps organize and execute the service-layer test cases together.

It allows the test methods to be executed through a single test suite.

## 8. Automated Testing Results

The complete test suite was executed using Maven.

**Command Used:**

```bash
mvn -U clean test
```

**Test Execution Results:**

| Test Result | Count |
|---|---:|
| Tests Run | 23 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |

**Build Status:** BUILD SUCCESS

All 23 automated test methods passed successfully.

## 9. How to Run the Project

1. Open the project in IntelliJ IDEA.
2. Ensure Java 21 and Maven are configured.
3. Load the Maven dependencies.
4. Open the project terminal.
5. Execute the following command:

```bash
mvn clean test
```

6. To execute the JUnit test suite, run `StudentTestSuite.java` from IntelliJ IDEA.

## 10. Learning Outcomes

Through this task, I learned:

- How to write unit tests using JUnit 5.
- How to use Mockito for dependency mocking.
- How to use `@Mock` and `@InjectMocks`.
- How to test service-layer business logic independently.
- How to verify method calls using Mockito.
- How to test exception scenarios using `assertThrows()`.
- How to organize test cases using JUnit Platform Suite.
- How to test CRUD operations and input validation.
- How to execute automated tests using Maven.
- How unit testing improves software reliability and maintainability.

## 11. Conclusion

This project helped me understand the importance of unit testing in Java application development. By implementing JUnit 5 and Mockito, I learned how to independently test service-layer functionality, mock repository dependencies and verify different application scenarios.

Successfully executing all 23 test cases with zero failures strengthened my understanding of automated testing, exception handling and writing reliable Java applications as part of my Java Development Internship at TEN.