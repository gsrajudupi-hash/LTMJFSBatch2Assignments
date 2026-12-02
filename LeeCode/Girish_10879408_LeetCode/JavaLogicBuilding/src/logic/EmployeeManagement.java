package logic;

import java.util.Scanner;

/**
* Author	:10879408
* Date		:Dec 2, 2026
* Time		:2:17:04 PM
* ProjectName	:JavaLogicBuilding
*/
public class EmployeeManagement {

	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Manager Name: ");
        String managerName = sc.nextLine();

        System.out.print("Enter Manager Salary: ");
        double managerSalary =
                Double.parseDouble(sc.nextLine());

        System.out.print(
                "Enter number of developers: "
        );

        int n = Integer.parseInt(sc.nextLine());

        Manager manager =
                new Manager(
                        managerName,
                        managerSalary,
                        n
                );

        for (int i = 0; i < n; i++) {

            System.out.println(
                    "\nDeveloper " + (i + 1)
            );

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary =
                    Double.parseDouble(
                            sc.nextLine()
                    );

            System.out.print(
                    "Enter Programming Language: "
            );

            String language = sc.nextLine();

            manager.addDeveloper(
                    new Developer(
                            name,
                            salary,
                            language
                    )
            );
        }

        System.out.println(
                "\n" + manager.getDetails()
        );

        sc.close();
    }
}
