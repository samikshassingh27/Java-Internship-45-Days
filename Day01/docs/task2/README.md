# Java Day 1 – Task 2
## OOP Business Hierarchy – Employee Management System

### 1. Project Overview

This project demonstrates the fundamental concepts of Object-Oriented Programming (OOP) in Java by developing a simple Employee Management System.

The system manages different types of employees, including full-time and part-time employees, and calculates their respective salaries.

### 2. Objectives

- Understand the four fundamental concepts of OOP.
- Implement encapsulation using private fields and getters/setters.
- Demonstrate inheritance using parent and child classes.
- Implement polymorphism through method overriding.
- Understand abstraction using abstract classes and interfaces.
- Apply OOP concepts to a real-world business scenario.

### 3. Technologies Used

- Java 21
- IntelliJ IDEA
- Apache Maven
- Git
- GitHub

### 4. Project Structure

```text
JavaDomainTasks
│
└── src
    └── main
        └── java
            ├── Main.java
            └── task2
                ├── Employee.java
                ├── Payable.java
                ├── FullTimeEmployee.java
                ├── PartTimeEmployee.java
                └── Main.java
```

### 5. OOP Concepts Implemented

**Encapsulation**

Employee details are declared as private variables. Getters and setters provide controlled access to these variables and help protect the data.

**Inheritance**

The `FullTimeEmployee` and `PartTimeEmployee` classes inherit common properties and methods from the abstract `Employee` class using the `extends` keyword.

**Polymorphism**

Both employee subclasses override the `calculateSalary()` method to provide their own salary calculation logic. The program uses parent-class references to demonstrate runtime polymorphism.

**Abstraction**

The abstract `Employee` class defines common employee behaviour and declares an abstract salary calculation method. The `Payable` interface defines a common payment calculation contract.

### 6. Salary Calculation

**Full-Time Employee**

Monthly Salary = ₹50,000

**Part-Time Employee**

Hourly Rate = ₹500

Hours Worked = 80

Salary = Hourly Rate × Hours Worked

Salary = ₹500 × 80 = ₹40,000

### 7. Sample Execution Output

```text
         EMPLOYEE MANAGEMENT SYSTEM

------------------------------------------
Employee ID: 101
Name: Rahul Sharma
Department: Software Development
Calculated Salary: Rs. 50000.00
Total Payment: Rs. 50000.00

------------------------------------------
Employee ID: 102
Name: Priya Mehta
Department: HR
Calculated Salary: Rs. 40000.00
Total Payment: Rs. 40000.00

       PROGRAM EXECUTED SUCCESSFULLY
```

### 8. How to Run the Project

1. Open the project in IntelliJ IDEA.
2. Navigate to `src/main/java/task2`.
3. Open `src/main/java/task2/Main.java`.
4. Click the Run button.
5. View the employee details and salary calculations in the console.

### 9. Learning Outcomes

Through this task, I gained practical knowledge of:

- Java classes and objects.
- Abstract classes and interfaces.
- Encapsulation and data protection.
- Inheritance and code reusability.
- Method overriding and runtime polymorphism.
- Implementing real-world business logic using OOP.

### 10. Conclusion

Successfully completed Java Day 1 – Task 2 by developing an Employee Management System using Java Object-Oriented Programming concepts.

The project demonstrates encapsulation, inheritance, polymorphism, abstraction, and interface implementation through a practical business scenario.

### 11. GitHub Repository

Repository: https://github.com/samikshassingh27/Java-Day-1

**Task:** Java Development – Day 1, Task 2

**Submitted by:** Samiksha Santosh Singh