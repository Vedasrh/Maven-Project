package com.company.training;

/**
 * Main Entry Point - Employee Management System
 * Day 11: Maven Fundamentals
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("==========================================");
        System.out.println("   EMPLOYEE MANAGEMENT SYSTEM - Day 11   ");
        System.out.println("   Built with Apache Maven 3.8.7          ");
        System.out.println("==========================================\n");

        EmployeeManager manager = new EmployeeManager();

        // Task 10: Add 3 Employees
        manager.addEmployee(new Employee(101, "Alice Johnson",  "Engineering",  85000.00));
        manager.addEmployee(new Employee(102, "Bob Smith",      "Marketing",    72000.00));
        manager.addEmployee(new Employee(103, "Carol Williams", "HR",           68000.00));

        // Display all employees
        manager.displayAllEmployees();

        // Find by ID demo
        System.out.println("\n--- Search by ID ---");
        Employee found = manager.findById(102);
        if (found != null) {
            System.out.println("Found: " + found);
        }

        System.out.println("\n✅ Maven Build & Execution Successful!");
    }
}
