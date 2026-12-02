package logic;

import java.util.Scanner;

/**
* Author	:10879408
* Date		:Dec 2, 2026
* Time		:2:38:05 PM
* ProjectName	:JavaLogicBuilding
*/
public class TaskManagementSystem {

	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TaskManager taskManager = new TaskManager();

        int choice;

        do {

            System.out.println("\n===== Task Management System =====");
            System.out.println("1. Add Task");
            System.out.println("2. Remove Task");
            System.out.println("3. Display All Tasks");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:

                    System.out.print("Enter task description: ");
                    String description = sc.nextLine();

                    System.out.print("Enter priority: ");
                    int priority = Integer.parseInt(sc.nextLine());

                    taskManager.addTask(description, priority);

                    break;

                case 2:

                    System.out.print("Enter task description to remove: ");
                    String removeDescription = sc.nextLine();

                    taskManager.removeTask(removeDescription);

                    break;

                case 3:

                    System.out.println("\nAll Tasks:");
                    taskManager.displayTasks();

                    break;

                case 4:

                    System.out.println("Exiting Task Management System.");

                    break;

                default:

                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 4);

        sc.close();
    }
}
