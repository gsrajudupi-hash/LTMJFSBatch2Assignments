package logic;

import java.util.HashSet;
import java.util.Set;

/**
* Author	:10879408
* Date		:Dec 2, 2026
* Time		:2:32:28 PM
* ProjectName	:JavaLogicBuilding
*/
public class StudentNameManager {

	private Set<String> names =
            new HashSet<>();

    public void addName(String name) {

        if (names.add(name)) {

            System.out.println(
                    "Added name: " + name
            );

        } else {

            System.out.println(
                    "Name already exists: "
                    + name
            );
        }
    }

    public void removeName(String name) {

        if (names.remove(name)) {

            System.out.println(
                    "Removed name: " + name
            );

        } else {

            System.out.println(
                    "Name not found: " + name
            );
        }
    }

    public boolean containsName(String name) {
        return names.contains(name);
    }

    public void displayNames() {
        System.out.println(
                "All student names: " + names
        );
    }
}
