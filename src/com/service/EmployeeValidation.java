package com.service;

import java.time.LocalDate;
import java.util.Map;

import com.core.Department;
import com.core.Employee;
import com.exception.CustException;

public class EmployeeValidation {
	
	public static Employee validateAllInputs(Map <Integer,Employee> map,int id, String name, Department dept, double salary, LocalDate joiningDate, String email,
			int experience)throws CustException{
		
		validateId(map,id);
		validateName(name);
		validateSalary(salary);
		validateJoiningDate(joiningDate);
		validateExperience(experience);	
		validateEmail(email);
		
//		return new Employee(id, name, Department.valueOf(dept), salary, LocalDate.parse(joiningDate), email, experience);
		return new Employee(id, name, dept, salary, joiningDate, email, experience);
	}

	private static void validateEmail(String email)throws CustException {
		if(email.isBlank() || email.isEmpty()) {
			throw new CustException("Invalid Email");
		}
		
	}

	private static void validateId(Map <Integer,Employee> map,int id) throws CustException{
		if(map.containsKey(id)) {
			throw new CustException("Duplicate Id ..");
		}
	}

	private static void validateSalary(double salary) throws CustException{
		if(salary<0) {
			throw new CustException("Salary Cannot be Negative");
		}
		
	}

	private static void validateExperience(int experience) throws CustException{
		if(experience<0) {
			throw new CustException("Experience cannot be Negative");
		}
		
	}

	private static void validateJoiningDate(LocalDate joiningDate) throws CustException{
//		LocalDate d=LocalDate.parse(joiningDate);
		if(joiningDate.isAfter(LocalDate.now())) {
			throw new CustException("joining Date cannot be in future..");
		}
		
	}

	private static void validateName(String name) throws CustException{
		if(name.isBlank() || name.isEmpty()) {
			throw new CustException("Name cannot be blank or Empty");
		}
		
	}

}
