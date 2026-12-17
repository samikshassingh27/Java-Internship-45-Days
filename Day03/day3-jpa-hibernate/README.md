# Day 3 – Task 1: JPA Hibernate SQL Connect

**Internship Domain:** Java Development  
**Task Level:** Level 3 – Beginner  
**Technology:** Java, Spring Boot, Spring Data JPA, Hibernate, MySQL  
**Submitted By:** Samiksha Santosh Singh

---

## 1. Project Overview

This project demonstrates database connectivity and relational database operations using Spring Boot, Spring Data JPA, Hibernate ORM and MySQL. The application implements a Student Management REST API that performs CRUD operations, custom JPQL queries, input validation and database interactions. It also includes automated repository and service tests to verify the main application functionalities.

## 2. Technologies Used

- Java 21
- Spring Boot 3.5.7
- Spring Data JPA
- Hibernate ORM
- MySQL 8.0
- Maven
- JUnit 5
- Mockito
- H2 In-Memory Database
- IntelliJ IDEA
- Postman

## 3. Project Structure

```text
day3-jpa-hibernate/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/internship/day3/task1/
│   │   │       ├── Day3JpaHibernateApplication.java
│   │   │       ├── entity/
│   │   │       │   └── Student.java
│   │   │       ├── repository/
│   │   │       │   └── StudentRepository.java
│   │   │       ├── service/
│   │   │       │   └── StudentService.java
│   │   │       ├── controller/
│   │   │       │   └── StudentController.java
│   │   │       └── exception/
│   │   │           ├── StudentNotFoundException.java
│   │   │           └── GlobalExceptionHandler.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       └── java/com/internship/day3/task1/
│           ├── repository/
│           │   └── StudentRepositoryTest.java
│           └── service/
│               └── StudentServiceTest.java
│
├── docs/
│   └── task1/
│       └── README.md
└── pom.xml
```

## 4. Features Implemented

### Student Management

- Add a new student.
- Retrieve all students.
- Retrieve a student by ID.
- Update student details.
- Delete a student.
- Search students by department.
- Search students based on minimum marks.
- Calculate department-wise average marks.

### JPA and Hibernate

- Entity mapping using `@Entity`.
- Primary key generation using `@Id` and `@GeneratedValue`.
- Database table mapping using `@Table`.
- Repository implementation using `JpaRepository`.
- Automatic database table creation and updating through Hibernate.

### Custom JPQL Queries

The application implements custom JPQL queries to:

1. Find students by department.
2. Find students with marks greater than or equal to a specified value.
3. Calculate average marks for a particular department.

### Input Validation

- Student name cannot be empty.
- Email must be valid.
- Department is required.
- Marks must be between 0 and 100.
- Duplicate email addresses are not allowed.

### Exception Handling

Global exception handling is implemented using `@RestControllerAdvice`.

The application handles:
- Student not found.
- Duplicate email addresses.
- Invalid input.
- Unexpected errors.

## 5. Database Configuration

**Database:** `day3_jpa_db`  
**Table:** `students`

MySQL connection is configured in `application.properties`.

Database credentials are managed through environment variables:

- `DB_USERNAME`
- `DB_PASSWORD`

Hibernate uses `ddl-auto=update` to create or update the database schema.

## 6. REST API Endpoints

**Base URL:** `http://localhost:8080/api/day3/students`

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/` | Add a student |
| GET | `/` | Retrieve all students |
| GET | `/{id}` | Retrieve student by ID |
| PUT | `/{id}` | Update student |
| DELETE | `/{id}` | Delete student |
| GET | `/department/{department}` | Search by department |
| GET | `/search/marks?minMarks=90` | Search by minimum marks |
| GET | `/average?department=Computer Science` | Calculate average marks |

## 7. Sample JSON Request

```json
{
  "name": "Samiksha Singh",
  "email": "samiksha@example.com",
  "department": "Artificial Intelligence",
  "marks": 95.5
}
```

## 8. Automated Testing

Automated tests are implemented using JUnit 5, Mockito, Spring Boot Test and H2.

### Repository Tests

- Find student by email.
- Find students by department.
- Find students by minimum marks.
- Calculate department-wise average marks.
- Check whether an email exists.

### Service Tests

- Successfully retrieve a student.
- Handle student not found.
- Successfully create a student.
- Reject duplicate email addresses.

### Run Tests

Execute the following Maven command:

```bash
mvn clean test
```

Repository tests use the H2 in-memory database, while service tests use Mockito.

## 9. How to Run the Application

1. Clone or download the project.
2. Open the project in IntelliJ IDEA.
3. Ensure Java 21 and Maven are configured.
4. Configure your MySQL database credentials.
5. Start MySQL Server.
6. Load Maven dependencies.
7. Run `Day3JpaHibernateApplication.java`.

The application runs at:

`http://localhost:8080`

## 10. Learning Outcomes

Through this task, I learned:

- How JPA and Hibernate work together.
- How to connect Spring Boot applications with MySQL.
- How to map Java classes to relational database tables.
- How to implement Spring Data JPA repositories.
- How to write custom JPQL queries.
- How to develop REST APIs using Spring Boot.
- How to implement input validation and exception handling.
- How to write automated repository and service tests.

## 11. Conclusion

This project helped me understand the practical implementation of Spring Data JPA, Hibernate ORM and MySQL database connectivity. It strengthened my understanding of database operations, repository patterns, JPQL queries, REST API development and automated testing as part of my Java Development Internship at TEN.