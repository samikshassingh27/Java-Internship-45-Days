# Java Development Internship – Day 3

## Project Overview

This repository contains my Day 3 assignment for the Java Development Internship.

The project demonstrates database connectivity using Spring Boot, Spring Data JPA, Hibernate and MySQL. It includes student management operations, custom JPQL queries and automated repository testing.

The project is developed using Java 21 and Maven in IntelliJ IDEA.

## Task 1: JPA Hibernate SQL Connect

### Objective

To connect a Spring Boot application with a MySQL database using Spring Data JPA and Hibernate, perform CRUD operations, create custom JPQL queries and test repository functionality.

### Technologies Used

- Java 21 (JDK)
- Spring Boot 3.5.7
- Spring Data JPA
- Hibernate
- MySQL 8.0
- Maven
- IntelliJ IDEA
- Postman
- JUnit 5
- Git and GitHub

### Features

- Student entity with validation.
- MySQL database connectivity.
- Automatic table creation using Hibernate.
- Add, view, update and delete student records.
- Search students by name and course.
- Retrieve top students.
- Calculate average marks.
- Custom JPQL queries.
- Automated repository tests.

### Project Structure

```text
JavaDomainTasks/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── internship/
│   │   │           └── day3/
│   │   │               └── task1/
│   │   │                   ├── Day3JpaApplication.java
│   │   │                   ├── controller/
│   │   │                   │   └── StudentController.java
│   │   │                   ├── entity/
│   │   │                   │   └── Student.java
│   │   │                   ├── repository/
│   │   │                   │   └── StudentRepository.java
│   │   │                   └── service/
│   │   │                       └── StudentService.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/
│           └── com/
│               └── internship/
│                   └── day3/
│                       └── task1/
│                           └── repository/
│                               └── StudentRepositoryTest.java
├── pom.xml
├── .gitignore
└── README.md
```

### Database Configuration

Database name: `day3_jpa_db`

Table name: `students`

The database password is configured using the `DB_PASSWORD` environment variable to avoid storing sensitive credentials in the project.

### API Endpoints

Base URL: `http://localhost:8080/api/day3/students`

| Operation | HTTP Method | Endpoint |
|---|---|---|
| Add Student | POST | `/api/day3/students` |
| Get All Students | GET | `/api/day3/students` |
| Get Student by ID | GET | `/api/day3/students/{id}` |
| Update Student | PUT | `/api/day3/students/{id}` |
| Delete Student | DELETE | `/api/day3/students/{id}` |
| Search by Name | GET | `/api/day3/students/search?keyword=Samiksha` |
| Search by Course | GET | `/api/day3/students/course/{course}` |
| Get Top Students | GET | `/api/day3/students/top` |
| Calculate Average Marks | GET | `/api/day3/students/average` |

### How to Run

1. Clone this repository:

```bash
git clone https://github.com/samikshassingh27/Java-Internship-45-Days.git
```

2. Open the project in IntelliJ IDEA.
3. Make sure JDK 21 and Maven are configured.
4. Create a MySQL database named `day3_jpa_db`.
5. Set the `DB_PASSWORD` environment variable with your MySQL root password.
6. Run the Spring Boot application:

```bash
mvn spring-boot:run "-Dspring-boot.run.main-class=com.internship.day3.task1.Day3JpaApplication"
```

7. Open Postman and test the API endpoints using the base URL.

### Run Automated Tests

Execute:

```bash
mvn clean test
```

### Learning Outcomes

- Learned Spring Data JPA and Hibernate integration.
- Connected a Spring Boot application with MySQL.
- Implemented CRUD operations.
- Created custom JPQL queries.
- Applied validation to entity fields.
- Tested repository methods using JUnit 5.
- Practiced REST API testing using Postman.

## Author

Samiksha Singh

GitHub: https://github.com/samikshassingh27

---

**Repository:** Java-Internship-45-Days

**Task:** Day 3 – Task 1: JPA Hibernate SQL Connect

**Internship:** Java Development