
package com.tester;

import com.core.Department;
import com.core.Employee;
import com.service.EmployeeServiceImpl;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class EmployeeTester {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeServiceImpl empService = new EmployeeServiceImpl();

        int choice = -1;

        do {

            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add new Employee");
            System.out.println("2. View Employee By Department");
            System.out.println("3. Display All Employees");
            System.out.println("4. Update Employee Salary");
            System.out.println("5. Delete Employee By ID");
            System.out.println("6. Search Employee By Name");
            System.out.println("7. Search Employee By Experience");
            System.out.println("8. Search Employee By Salary Range");
            System.out.println("0. Exit");

            try {

                System.out.print("Enter your choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                case 1:

                    System.out.println("\nEnter Employee Details");

                    System.out.print("Enter ID: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department (IT/FINANCE/MARKETING/SALES): ");
                    Department dept = Department.valueOf(
                            sc.nextLine().trim().toUpperCase());

                    System.out.print("Enter Salary: ");
                    double salary = Double.parseDouble(sc.nextLine());

                    System.out.print("Enter Joining Date (yyyy-MM-dd): ");
                    LocalDate joiningDate = LocalDate.parse(sc.nextLine());

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Experience: ");
                    int experience = Integer.parseInt(sc.nextLine());

                    String result = empService.addEmployee(
                            id, name, dept, salary,
                            joiningDate, email, experience);

                    System.out.println(result);

                    break;

                case 2:

                    System.out.print("Enter Department: ");
                    Department searchDept = Department.valueOf(
                            sc.nextLine().trim().toUpperCase());

                    List<Employee> list =
                            empService.viewEmpByDeptName(searchDept);

                    if (list.isEmpty()) {
                        System.out.println("No employee found!");
                    } else {
                        for (Employee emp : list) {
                            System.out.println(emp);
                        }
                    }

                    break;

                case 3:

                    empService.displayEmployees();

                    break;

                case 4:

                    System.out.print("Enter Employee ID: ");
                    int updateId = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter New Salary: ");
                    double newSalary = Double.parseDouble(sc.nextLine());

                    empService.updateEmpSalary(updateId, newSalary);

                    break;

                case 5:

                    System.out.print("Enter Employee ID to delete: ");
                    int deleteId = Integer.parseInt(sc.nextLine());

                    empService.deleteEmpById(deleteId);

                    break;

                case 6:

                    System.out.print("Enter Employee Name: ");
                    String searchName = sc.nextLine();

                    empService.searchEmployeeByName(searchName);

                    break;

                case 7:

                    System.out.print("Enter Minimum Experience: ");
                    int exp = Integer.parseInt(sc.nextLine());

                    empService.viewEmpByExperience(exp);

                    break;

                case 8:

                    System.out.print("Enter Minimum Salary: ");
                    double min = Double.parseDouble(sc.nextLine());

                    System.out.print("Enter Maximum Salary: ");
                    double max = Double.parseDouble(sc.nextLine());

                    empService.viewEmpBySalaryRange(min, max);

                    break;

                case 0:

                    System.out.println("Exiting Employee Management System...");
                    break;

                default:

                    System.out.println("Invalid choice! Try again.");

                    break;
                }

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());
                System.out.println("Please try again!");

            }

        } while (choice != 0);

        sc.close();
    }
}
