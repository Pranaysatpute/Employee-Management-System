package com.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.core.Department;
import com.core.Employee;
import com.exception.CustException;

public class EmployeeServiceImpl implements EmployeeService {
	Map <Integer,Employee> map;
	
	public EmployeeServiceImpl() {
		map=new HashMap<>();
		
		map.put(1, new Employee(1,"Yash",Department.IT,4000.0,LocalDate.of(2022, 10, 06),"yash@gmail.com",1));
		map.put(2, new Employee(2,"Kunal",Department.FINANCE,9000.0,LocalDate.of(2021, 11, 06),"kunal@gmail.com",2));
		map.put(3, new Employee(3,"kartavya",Department.MARKETING,2000.0,LocalDate.of(2023, 11, 07),"kartavya@gmail.com",3));
		map.put(4, new Employee(4,"Arsh",Department.SALES,6000.0,LocalDate.of(2020, 11, 07),"arsh@gmail.com",8));
		map.put(5, new Employee(5,"Ritesh",Department.IT,10000.0,LocalDate.of(2025, 10, 06),"rietsh@gmail.com",4));
	}
	

	@Override
	public String addEmployee(int id, String name, Department dept, double salary, LocalDate joiningDate, String email,
			int experience) throws CustException {
//		Employee emp=EmployeeValidation.validateAllInputs(map, id, name, email, salary, name, email, experience);
		Employee emp = EmployeeValidation.validateAllInputs(
			    map, id, name, dept, salary, joiningDate, email, experience
			);
//		Map <Integer,Employee> map,int id, String name, Department dept, double salary, LocalDate joiningDate, String email,
//		int experience
		map.put(id, emp);
		return "Data inserted";
	}


	@Override
	public List<Employee> viewEmpByDeptName(Department dept) throws CustException {
		List<Employee> list=new ArrayList<>();
		
		for(Employee emp:map.values()) {
			if(emp.getDept()==dept) {
				list.add(emp);
			}
		}
		if(list.isEmpty()) {
			System.out.println("No emp found");
		
		}
		return list;
		
	}


	@Override
	public void displayEmployees() {
		for(Employee emp: map.values()) {
			System.out.println(emp);
		}
		
	}


	@Override
	public void updateEmpSalary(int Id, double salary) throws CustException {
		Employee emp=map.get(Id);
		emp.setSalary(salary);
		System.out.println("Salary updated !!");
		
	}


	@Override
	public void deleteEmpById(int Id) throws CustException {
		if(map.containsKey(Id)) {
			map.remove(Id);
			System.out.println("emp deleted successfully !!");
			return ;
		}
		System.out.println("Emp Not Found !!");
		
	}


	@Override
	public void searchEmployeeByName(String name) throws CustException {
		for(Employee emp:map.values()) {
			if(emp.getName()==name) {
				System.out.println(emp);
			}
		}
		
	}


	@Override
	public void viewEmpByExperience(int experience) throws CustException {
		for(Employee emp:map.values()) {
			if(emp.getExperience()>experience) {
				System.out.println(emp);
			}
		}
		
	}


	@Override
	public void viewEmpBySalaryRange(double min, double max) throws CustException {
		for(Employee emp:map.values()) {
			if(emp.getSalary()>=min && emp.getSalary()<=max) {
				System.out.println(emp);
			}
			
		}
		
	}
	

}
