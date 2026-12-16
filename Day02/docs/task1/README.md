# Day 2 – Task 1: Student Management System

## Project Overview
A Java-based Student Management System developed using the Java Collections Framework. The application manages student records through collections such as HashMap, HashSet, ArrayList and Comparator.

## Technologies Used
- Java
- Maven
- IntelliJ IDEA
- Git and GitHub

## Concepts Implemented

1. **HashMap:** Stores student records using unique student IDs.
2. **HashSet:** Maintains unique student email addresses.
3. **ArrayList:** Stores student records for sorting.
4. **Comparator:** Sorts students alphabetically by name.
5. **OOP:** Uses classes, objects, encapsulation and methods.
6. **Exception Handling:** Handles invalid inputs with meaningful error messages.

## Project Structure

```text
day02/
└── task1/
    ├── model/
    │   └── Student.java
    ├── repository/
    │   └── StudentRepository.java
    ├── service/
    │   └── StudentService.java
    └── Main.java
```

## Features

- Add student records.
- Display all students.
- Search students by ID.
- Update student details.
- Delete student records.
- Display students in alphabetical order.
- Validate student IDs, names, emails and marks.
- Prevent duplicate student IDs and email addresses.
- Display meaningful error messages.

## Sample Execution

The application was successfully executed and tested.

Three student records were added:
- Samiksha – 95.5 marks
- Rahul – 87.0 marks
- Aarav – 91.5 marks

The application successfully demonstrated searching, sorting, updating, deleting and input validation.

## Testing Results

| Test | Result |
|---|---|
| Add students | Passed |
| Display students | Passed |
| Search student | Passed |
| Sort students | Passed |
| Update student | Passed |
| Delete student | Passed |
| Invalid input validation | Passed |

## How to Run

1. Open the project in IntelliJ IDEA.
2. Navigate to `com.internship.day02.task1.Main`.
3. Run the `main()` method.
4. View the results in the Run console.

## Conclusion

This task provided practical experience with the Java Collections Framework and demonstrated how Map, Set and List implementations can be used to build an organized student management application.