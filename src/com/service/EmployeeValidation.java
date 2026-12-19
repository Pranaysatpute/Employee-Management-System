
package com.service;

import com.core.Department;
import com.core.Employee;
import com.exception.CustException;
import java.time.LocalDate;
import java.util.Map;

public class EmployeeValidation {

    public static Employee validateAllInputs(
            Map<Integer, Employee> map,
            int id,
            String name,
            Department dept,
            double salary,
            LocalDate joiningDate,
            String email,
            int experience) throws CustException {

        validateId(map, id);
        validateName(name);
        validateDepartment(dept);
        validateSalary(salary);
        validateJoiningDate(joiningDate);
        validateExperience(experience);
        validateEmail(email);

        return new Employee(
                id, name.trim(), dept, salary,
                joiningDate, email.trim(), experience
        );
    }

    // Validate Employee ID
    private static void validateId(
            Map<Integer, Employee> map, int id)
            throws CustException {

        if (id <= 0) {
            throw new CustException("ID must be positive!");
        }

        if (map.containsKey(id)) {
            throw new CustException("Duplicate ID!");
        }
    }

    // Validate Employee Name
    private static void validateName(String name)
            throws CustException {

        if (name == null || name.isBlank()) {
            throw new CustException("Name cannot be empty!");
        }
    }

    // Validate Department
    private static void validateDepartment(Department dept)
            throws CustException {

        if (dept == null) {
            throw new CustException("Department cannot be null!");
        }
    }

    // Validate Salary
    private static void validateSalary(double salary)
            throws CustException {

        if (salary < 0 || !Double.isFinite(salary)) {
            throw new CustException("Invalid salary!");
        }
    }

    // Validate Joining Date
    private static void validateJoiningDate(LocalDate joiningDate)
            throws CustException {

        if (joiningDate == null) {
            throw new CustException("Joining date cannot be null!");
        }

        if (joiningDate.isAfter(LocalDate.now())) {
            throw new CustException("Joining date cannot be in future!");
        }
    }

    // Validate Experience
    private static void validateExperience(int experience)
            throws CustException {

        if (experience < 0) {
            throw new CustException("Experience cannot be negative!");
        }
    }

    // Validate Email
    private static void validateEmail(String email)
            throws CustException {

        if (email == null || email.isBlank()) {
            throw new CustException("Email cannot be empty!");
        }

        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

        if (!email.trim().matches(regex)) {
            throw new CustException("Invalid email format!");
        }
    }
}
