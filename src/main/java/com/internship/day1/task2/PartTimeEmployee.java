package com.internship.day1.task2;

public class PartTimeEmployee extends Employee implements Payable {

    private double hourlyRate;
    private int hoursWorked;

    public PartTimeEmployee(int employeeId, String name,
                            String department, double hourlyRate,
                            int hoursWorked) {

        super(employeeId, name, department);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }

    @Override
    public double calculatePayment() {
        return calculateSalary();
    }
}