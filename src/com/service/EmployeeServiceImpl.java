
package com.service;

import com.core.Department;
import com.core.Employee;
import com.exception.CustException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmployeeServiceImpl implements EmployeeService {

    Map<Integer, Employee> map;

    public EmployeeServiceImpl() {

        map = new HashMap<>();

        map.put(1, new Employee(1, "Yash", Department.IT, 4000.0,
                LocalDate.of(2022, 10, 6), "yash@gmail.com", 1));

        map.put(2, new Employee(2, "Kunal", Department.FINANCE, 9000.0,
                LocalDate.of(2021, 11, 6), "kunal@gmail.com", 2));

        map.put(3, new Employee(3, "kartavya", Department.MARKETING, 2000.0,
                LocalDate.of(2023, 11, 7), "kartavya@gmail.com", 3));

        map.put(4, new Employee(4, "Arsh", Department.SALES, 6000.0,
                LocalDate.of(2020, 11, 7), "arsh@gmail.com", 8));

        map.put(5, new Employee(5, "Ritesh", Department.IT, 10000.0,
                LocalDate.of(2025, 10, 6), "ritesh@gmail.com", 4));
    }

    // Add Employee
    @Override
    public String addEmployee(int id, String name, Department dept,
            double salary, LocalDate joiningDate, String email,
            int experience) throws CustException {

        Employee emp = EmployeeValidation.validateAllInputs(
                map, id, name, dept, salary, joiningDate, email, experience);

        map.put(id, emp);

        return "Employee inserted successfully!";
    }

    // View Employees By Department
    @Override
    public List<Employee> viewEmpByDeptName(Department dept)
            throws CustException {

        List<Employee> list = new ArrayList<>();

        for (Employee emp : map.values()) {

            if (emp.getDept() == dept) {
                list.add(emp);
            }
        }

        return list;
    }

    // Display All Employees
    @Override
    public void displayEmployees() {

        if (map.isEmpty()) {
            System.out.println("No employees available!");
            return;
        }

        for (Employee emp : map.values()) {
            System.out.println(emp);
        }
    }

    // Update Employee Salary
    @Override
    public void updateEmpSalary(int id, double salary)
            throws CustException {

        Employee emp = map.get(id);

        if (emp == null) {
            throw new CustException("Employee ID not found!");
        }

        if (salary < 0) {
            throw new CustException("Salary cannot be negative!");
        }

        emp.setSalary(salary);

        System.out.println("Salary updated successfully!");
    }

    // Delete Employee
    @Override
    public void deleteEmpById(int id) throws CustException {

        Employee emp = map.remove(id);

        if (emp == null) {
            throw new CustException("Employee ID not found!");
        }

        System.out.println("Employee deleted successfully!");
    }

    // Search Employee By Name
    @Override
    public void searchEmployeeByName(String name)
            throws CustException {

        if (name == null || name.isBlank()) {
            throw new CustException("Employee name cannot be empty!");
        }

        boolean found = false;

        for (Employee emp : map.values()) {

            if (emp.getName().equalsIgnoreCase(name)) {
                System.out.println(emp);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Employee not found!");
        }
    }

    // View Employees By Experience
    @Override
    public void viewEmpByExperience(int experience)
            throws CustException {

        if (experience < 0) {
            throw new CustException("Experience cannot be negative!");
        }

        boolean found = false;

        for (Employee emp : map.values()) {

            if (emp.getExperience() > experience) {
                System.out.println(emp);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employee found!");
        }
    }

    // View Employees By Salary Range
    @Override
    public void viewEmpBySalaryRange(double min, double max)
            throws CustException {

        if (min < 0 || max < 0 || min > max) {
            throw new CustException("Invalid salary range!");
        }

        boolean found = false;

        for (Employee emp : map.values()) {

            if (emp.getSalary() >= min && emp.getSalary() <= max) {
                System.out.println(emp);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employee found in this salary range!");
        }
    }
}
