package com.tester;

import java.time.LocalDate;
import java.util.Scanner;

import com.core.Department;
import com.exception.CustException;
import com.service.EmployeeServiceImpl;

public class EmployeeTester {

	public static void main(String[] args){

		Scanner sc = new Scanner(System.in);

		EmployeeServiceImpl empService = new EmployeeServiceImpl();

		int choice;

		try {
			
			do {
				System.out.println("\n1. Add new Employee");
				System.out.println("2. View Employee By dept name");
				System.out.println("3. Display all Employees");
				System.out.println("4. update emp Salary");
				System.out.println("5. Delete emp By Id");
				System.out.println("6. Search for an emp By name");
				System.out.println("7. Search for an emp By experience");
				System.out.println("8. Search an Emp By salary Range");
				System.out.println("0. Exit");
				System.out.println("Enter your choice");

				choice = sc.nextInt();
				sc.nextLine();

				switch (choice) {

				case 1:

					System.out.println("Enter Employee details");

					String str =empService.addEmployee(7, "pranay", Department.IT, 50000.0, LocalDate.of(2026, 12, 15),
							"pranay@gmail.com", 1);
//								empService.addEmployee(sc.nextInt(), sc.next(),sc.next() ,
//					sc.nextDouble(), sc.next(), sc.next(), sc.next(), sc.nextInt());
					String st=empService.addEmployee(sc.nextInt(), sc.next(), Department.valueOf(sc.next().toUpperCase()), sc.nextDouble(), LocalDate.parse(sc.next()), sc.next(), sc.nextInt());
					System.out.println(str);

					break;
					
				case 2:
					System.out.println(empService.viewEmpByDeptName(Department.IT));
					break;
					
				case 3:
					empService.displayEmployees();
					break;
					
				case 4:
					empService.updateEmpSalary(2, 10000.0);
					break;
				
					
				case 5:
					empService.deleteEmpById(2);
					break;
				
				case 6:
					empService.searchEmployeeByName("Arsh");
					break;
				
				case 7:
					empService.viewEmpByExperience(3);
					break;
					
				case 8:
				empService.viewEmpBySalaryRange(1000, 10000);
				break;

				case 0:

					System.out.println("Exiting application...");
					break;

				default:

					System.out.println("Invalid inputs");
					break;
				}

			} while (choice != 0);

			sc.close();
			
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
}