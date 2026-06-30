package com.company.training;

import java.util.ArrayList;
import java.util.List;

/**
 * EmployeeManager - handles employee operations
 */
public class EmployeeManager {

    private List<Employee> employees = new ArrayList<>();

    // Add employee
    public void addEmployee(Employee emp) {
        employees.add(emp);
        System.out.println("✔ Added: " + emp.getName());
    }

    // Display all employees
    public void displayAllEmployees() {
        System.out.println("\n========== EMPLOYEE DETAILS ==========");
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        for (Employee emp : employees) {
            emp.displayDetails();
        }
        System.out.println("Total Employees: " + employees.size());
    }

    // Get count
    public int getEmployeeCount() {
        return employees.size();
    }

    // Find by ID
    public Employee findById(int id) {
        for (Employee emp : employees) {
            if (emp.getId() == id) return emp;
        }
        return null;
    }
}
