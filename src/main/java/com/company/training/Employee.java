package com.company.training;

import org.apache.commons.lang3.StringUtils;

/**
 * Employee Model Class
 * Demonstrates OOP concepts: encapsulation, constructors, getters/setters
 */
public class Employee {

    // Fields
    private int id;
    private String name;
    private String department;
    private double salary;

    // Constructor
    public Employee(int id, String name, String department, double salary) {
        this.id         = id;
        this.name       = StringUtils.trimToEmpty(name);       // commons-lang3 usage
        this.department = StringUtils.trimToEmpty(department);
        this.salary     = salary;
    }

    // Getters
    public int    getId()         { return id; }
    public String getName()       { return name; }
    public String getDepartment() { return department; }
    public double getSalary()     { return salary; }

    // Setters
    public void setName(String name)             { this.name = StringUtils.trimToEmpty(name); }
    public void setDepartment(String department) { this.department = StringUtils.trimToEmpty(department); }
    public void setSalary(double salary)         { this.salary = salary; }

    // Display employee details
    public void displayDetails() {
        System.out.println("------------------------------------");
        System.out.println("Employee ID   : " + id);
        System.out.println("Name          : " + name);
        System.out.println("Department    : " + department);
        System.out.printf ("Salary        : $%.2f%n", salary);
        System.out.println("------------------------------------");
    }

    @Override
    public String toString() {
        return String.format("Employee{id=%d, name='%s', dept='%s', salary=%.2f}",
                id, name, department, salary);
    }
}
