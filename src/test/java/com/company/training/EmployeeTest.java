package com.company.training;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit Tests for Employee Management System
 */
public class EmployeeTest {

    @Test
    public void testEmployeeCreation() {
        Employee emp = new Employee(1, "Alice", "Engineering", 85000.00);
        assertEquals(1, emp.getId());
        assertEquals("Alice", emp.getName());
        assertEquals("Engineering", emp.getDepartment());
        assertEquals(85000.00, emp.getSalary(), 0.01);
    }

    @Test
    public void testEmployeeManager_AddAndCount() {
        EmployeeManager manager = new EmployeeManager();
        manager.addEmployee(new Employee(1, "Alice", "Engineering", 85000.00));
        manager.addEmployee(new Employee(2, "Bob",   "Marketing",   72000.00));
        assertEquals(2, manager.getEmployeeCount());
    }

    @Test
    public void testFindById() {
        EmployeeManager manager = new EmployeeManager();
        manager.addEmployee(new Employee(101, "Alice", "Engineering", 85000.00));
        Employee found = manager.findById(101);
        assertNotNull(found);
        assertEquals("Alice", found.getName());
    }

    @Test
    public void testFindById_NotFound() {
        EmployeeManager manager = new EmployeeManager();
        assertNull(manager.findById(999));
    }
}
