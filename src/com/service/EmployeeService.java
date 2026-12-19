package com.service;

import java.time.LocalDate;
import java.util.List;

import com.core.Department;
import com.core.Employee;
import com.exception.CustException;

public interface EmployeeService {

	public String addEmployee(int id, String name, Department dept, double salary, LocalDate joiningDate, String email,
			int experience) throws CustException;

	public List<Employee> viewEmpByDeptName(Department dept) throws CustException;

	public void displayEmployees();

	public void updateEmpSalary(int Id, double salary) throws CustException;

	public void deleteEmpById(int Id) throws CustException;

	public void searchEmployeeByName(String name) throws CustException;

	public void viewEmpByExperience(int experience) throws CustException;

	public void viewEmpBySalaryRange(double min, double max) throws CustException;

}
