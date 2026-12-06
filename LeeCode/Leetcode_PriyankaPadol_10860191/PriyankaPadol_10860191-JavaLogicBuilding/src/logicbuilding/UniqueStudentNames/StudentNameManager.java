package logicbuilding.UniqueStudentNames;

import java.util.HashSet;
import java.util.Set;

public class StudentNameManager {

    private Set<String> names;

    public StudentNameManager() {
        names = new HashSet<>();
    }

    // Add student name
    public void addName(String name) {

        if (names.add(name)) {

            System.out.println("Added name: " + name);

        } else {

            System.out.println("Name already exists: " + name);
        }
    }

    // Remove student name
    public void removeName(String name) {

        if (names.remove(name)) {

            System.out.println("Removed name: " + name);

        } else {

            System.out.println("Name not found: " + name);
        }
    }

    // Check whether student exists
    public boolean containsName(String name) {

        return names.contains(name);
    }

    // Display all names
    public Set<String> getAllNames() {

        return names;
    }
}