package com.internship.day1.task2;

public class Main {

    public static void main(String[] args) {

        System.out.println("EMPLOYEE MANAGEMENT SYSTEM");

        FullTimeEmployee emp1 = new FullTimeEmployee(
                101, "Rahul Sharma", "IT", 50000
        );

        PartTimeEmployee emp2 = new PartTimeEmployee(
                102, "Priya Mehta", "HR", 500, 80
        );

        emp1.setDepartment("Software Development");

        Employee[] employees = {emp1, emp2};

        for (Employee emp : employees) {
            System.out.println("\n--------------------------------------");

            emp.displayDetails();

            System.out.println("Calculated Salary: Rs. "
                    + emp.calculateSalary());

            Payable payment = (Payable) emp;

            System.out.println("Total Payment: Rs. "
                    + payment.calculatePayment());
        }

        System.out.println("PROGRAM EXECUTED SUCCESSFULLY");
    }
}
