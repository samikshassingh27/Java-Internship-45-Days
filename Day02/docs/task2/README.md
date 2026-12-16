# JAVA DEVELOPMENT - DAY 2
## TASK 2: INPUT VALIDATION AND GLOBAL EXCEPTION HANDLING

**Submitted By:** Samiksha Santosh Singh  
**Domain:** Java Development  
**Technology:** Java, Spring Boot, Spring Validation, REST API

---

## 1. Project Overview

This task focuses on implementing input validation and global exception handling in a Spring Boot Student Management REST API.

The objective is to ensure that invalid student data is rejected with meaningful validation messages and that application errors are handled gracefully using appropriate HTTP status codes.

## 2. Technologies Used

- Java
- Spring Boot
- Spring Web
- Spring Validation
- Maven
- REST API
- JSON
- IntelliJ IDEA
- Postman / PowerShell

## 3. Features Implemented

1. Input validation for student details.
2. Validation of student name.
3. Email format validation.
4. Course field validation.
5. Custom exception for students not found.
6. Global exception handling.
7. Structured JSON error responses.
8. Appropriate HTTP status codes.

## 4. Validation Testing

An invalid student request was submitted with:
- Empty student name.
- Invalid email address.
- Empty course.

**API Endpoint:**
`POST http://localhost:8080/api/students`

**Expected HTTP Status:** 400 Bad Request

The API successfully returned field-specific validation messages.

## 5. Exception Handling Testing

A request was made to retrieve a student with a nonexistent ID.

**API Endpoint:**
`GET http://localhost:8080/api/students/999`

**Expected HTTP Status:** 404 Not Found

**Response Message:**
`Student not found with ID: 999`

The API successfully returned a structured JSON error response.

## 6. Sample Error Response

```json
{
  "status": 404,
  "error": "Not Found",
  "message": "Student not found with ID: 999",
  "fieldErrors": {}
}
```

## 7. Testing Results

| Test Case | Expected Result | Status |
|---|---|---|
| Empty student name | HTTP 400 | Passed |
| Invalid email | HTTP 400 | Passed |
| Empty course | HTTP 400 | Passed |
| Nonexistent student ID | HTTP 404 | Passed |
| Structured JSON error response | Valid JSON | Passed |

## 8. How to Run the Project

1. Open the project in IntelliJ IDEA.
2. Ensure Maven dependencies are installed.
3. Run the Spring Boot application.
4. Wait until the application starts on port 8080.
5. Test the REST API endpoints using Postman or PowerShell.

## 9. Conclusion

Successfully implemented input validation and global exception handling in a Spring Boot REST API.

The application now rejects invalid input with meaningful field-level messages and handles nonexistent student records using appropriate HTTP status codes.

This task improved my understanding of Spring Boot validation, custom exceptions, REST API error handling, and structured JSON responses.