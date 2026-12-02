package logic;

import java.util.Scanner;

/**
* Author	:10879408
* Date		:Dec 2, 2026
* Time		:2:33:18 PM
* ProjectName	:JavaLogicBuilding
*/
public class UniqueStudentNames {

	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentNameManager manager =
                new StudentNameManager();

        System.out.print(
                "Enter number of students: "
        );

        int n =
                Integer.parseInt(
                        sc.nextLine()
                );

        for (int i = 0; i < n; i++) {

            System.out.print(
                    "Enter student name: "
            );

            String name = sc.nextLine();

            manager.addName(name);
        }

        System.out.print(
                "Enter name to search: "
        );

        String search = sc.nextLine();

        System.out.println(
                "Contains " + search + "? "
                + manager.containsName(search)
        );

        System.out.print(
                "Enter name to remove: "
        );

        String remove = sc.nextLine();

        manager.removeName(remove);

        manager.displayNames();

        sc.close();
    }
}
