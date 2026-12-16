package com.internship.day1.task2;

public class FullTimeEmployee extends Employee implements Payable {

    private double monthlySalary;

    public FullTimeEmployee(int employeeId, String name,
                            String department, double monthlySalary) {

        super(employeeId, name, department);
        this.monthlySalary = monthlySalary;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public void setMonthlySalary(double monthlySalary) {
        if (monthlySalary > 0) {
            this.monthlySalary = monthlySalary;
        }
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }

    @Override
    public double calculatePayment() {
        return calculateSalary();
    }
}