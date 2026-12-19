package com.core;

import java.time.LocalDate;

//1.  EMPLOYEE DETAILS Each employee must contain:
//
//-   Employee ID: String (Unique)
//-   Employee Name: String
//-   Department: Enum
//-   Designation: String
//-   Salary: double
//-   Joining Date: LocalDate
//-   Email: String
//-   Experience: int
//Department enum values: IT, HR, FINANCE, MARKETING, SALES, OPERATIONS

public class Employee {
	
	private int Id;
	private String name;
	private Department dept;
	private double salary;
	private LocalDate joiningDate;
	private String email;
	private int experience ;
	
	
	public Employee(int id, String name, Department dept, double salary, LocalDate joiningDate, String email,
			int experience) {
		super();
		Id = id;
		this.name = name;
		this.dept = dept;
		this.salary = salary;
		this.joiningDate = joiningDate;
		this.email = email;
		this.experience = experience;
	}
	
	
	public int getId() {
		return Id;
	}
	public void setId(int id) {
		Id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Department getDept() {
		return dept;
	}
	public void setDept(Department dept) {
		this.dept = dept;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public LocalDate getJoiningDate() {
		return joiningDate;
	}
	public void setJoiningDate(LocalDate joiningDate) {
		this.joiningDate = joiningDate;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public int getExperience() {
		return experience;
	}
	public void setExperience(int experience) {
		this.experience = experience;
	}
	
	
	@Override
	public String toString() {
		return "Employee [Id=" + Id + ", name=" + name + ", dept=" + dept + ", salary=" + salary + ", joiningDate="
				+ joiningDate + ", email=" + email + ", experience=" + experience + "]";
	}
	
	
	

}
