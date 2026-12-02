package com.example;

import com.example.dao.EmployeeDAO;
import com.example.model.Employee;
import com.example.service.EmployeeService;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        while (true) {
            System.out.println(" EMPLOYEE MANAGEMENT SYSTEM");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Find Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Employee Details with Department");
            System.out.println("7. Department-wise Employee Count");
            System.out.println("8. Execute Stored Procedure");
            System.out.println("9. Transfer Employee");
            System.out.println("10. Transaction Demonstration");
            System.out.println("11. Batch Insert Employees");
            System.out.println("12. Exit");

            System.out.print("Enter your choice: ");
            try {
                int choice = Integer.parseInt(sc.nextLine());
                try {
                    switch (choice) {
                        case 1:
                            System.out.print("Enter Employee Name: ");
                            String name = sc.nextLine();
                            System.out.print("Enter Email: ");
                            String email = sc.nextLine();
                            System.out.print("Enter Salary: ");
                            double salary = Double.parseDouble(sc.nextLine());
                            System.out.print("Enter Department ID: ");
                            int deptId = Integer.parseInt(sc.nextLine());
                            Employee employee = new Employee(
                                    0, name, email, salary, deptId);
                            service.addEmployee(employee);
                            break;

                        case 2:
                            List<Employee> employees = service.getAllEmployees();
                            employees.forEach(System.out::println);
                            break;

                        case 3:
                            System.out.print("Enter Employee ID: ");
                            int searchId = Integer.parseInt(sc.nextLine());
                            Employee emp = service.getEmployeeById(searchId);
                            if (emp != null) {
                                System.out.println(emp);
                            } else {
                                System.out.println("Employee not found");
                            }
                            break;

                        case 4:
                            System.out.print("Enter Employee ID: ");
                            int updateId = Integer.parseInt(sc.nextLine());
                            System.out.print("Enter New Name: ");
                            String newName = sc.nextLine();
                            System.out.print("Enter New Email: ");
                            String newEmail = sc.nextLine();
                            System.out.print("Enter New Salary: ");
                            double newSalary = Double.parseDouble(sc.nextLine());
                            System.out.print("Enter Department ID: ");
                            int newDept = Integer.parseInt(sc.nextLine());
                            Employee updatedEmployee = new Employee(updateId, newName, newEmail, newSalary, newDept);
                            service.updateEmployee(updatedEmployee);
                            break;

                        case 5:
                            System.out.print("Enter Employee ID: ");
                            int deleteId = Integer.parseInt(sc.nextLine());
                            service.deleteEmployee(deleteId);
                            break;

                        case 6:
                            service.getEmployeeDepartmentDetails();
                            break;

                        case 7:
                            service.getDepartmentWiseEmployeeCount();
                            break;

                        case 8:
                            System.out.println("1. Get Employee By ID");
                            System.out.println("2. Get Department Employee Count");
                            int procedureChoice = Integer.parseInt(sc.nextLine());
                            if (procedureChoice == 1) {
                                System.out.print("Enter Employee ID: ");
                                int id = Integer.parseInt(sc.nextLine());
                                service.executeEmployeeProcedure(id);
                            } else if (procedureChoice == 2) {
                                System.out.print("Enter Department ID: ");
                                int id = Integer.parseInt(sc.nextLine());
                                service.executeCountProcedure(id);
                            } else {
                                System.out.println("Invalid choice");
                            }
                            break;

                        case 9:
                            System.out.print("Enter Employee ID: ");
                            int transferId = Integer.parseInt(sc.nextLine());
                            System.out.print("Enter New Department ID: ");
                            int departmentId = Integer.parseInt(sc.nextLine());
                            service.transferEmployee(transferId, departmentId);
                            break;

                        case 10:
                            System.out.println("Transaction demonstration");
                            System.out.print("Enter Employee ID: ");
                            int empId = Integer.parseInt(sc.nextLine());
                            System.out.print("Enter New Department ID: ");
                            int newDepartment = Integer.parseInt(sc.nextLine());
                            service.transferEmployee(empId, newDepartment);
                            break;

                        case 11:
                            List<Employee> batchEmployees = new java.util.ArrayList<>();
                            System.out.print("How many employees? ");
                            int count = Integer.parseInt(sc.nextLine());
                            for (int i = 0; i < count; i++) {
                                System.out.print("Enter Name: ");
                                String batchName = sc.nextLine();
                                System.out.print("Enter Email: ");
                                String batchEmail = sc.nextLine();
                                System.out.print("Enter Salary: ");
                                double batchSalary = Double.parseDouble(sc.nextLine());
                                System.out.print("Enter Department ID: ");
                                int batchDept = Integer.parseInt(sc.nextLine());
                                batchEmployees.add(new Employee(0, batchName, batchEmail, batchSalary, batchDept));
                            }
                            new EmployeeDAO().batchInsertEmployees(batchEmployees);
                            break;

                        case 12:
                            System.out.println("Application Closed");
                            sc.close();
                            return;
                        default:
                            System.out.println("Invalid choice");
                    }
                } catch (SQLException e) {
                    System.out.println("Database Error: " + e.getMessage());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter valid numbers.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid menu option.");
            }
        }
    }
}