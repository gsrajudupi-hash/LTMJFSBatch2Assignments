package Logicbuild;

import java.util.HashSet;
import java.util.Set;

class StudentManager {

    Set<String> names = new HashSet<>();

    void addName(String name) {

        if (names.add(name)) {
            System.out.println("Added name: " + name);
        } else {
            System.out.println("Name already exists: " + name);
        }
    }

    void removeName(String name) {

        if (names.remove(name)) {
            System.out.println("Removed name: " + name);
        } else {
            System.out.println("Name not found: " + name);
        }
    }

    boolean containsName(String name) {
        return names.contains(name);
    }

    Set<String> getAllNames() {
        return new HashSet<>(names);
    }
}

public class UniqueStudentNames {

    public static void main(String[] args) {

        StudentManager manager = new StudentManager();

        manager.addName("Alice");
        manager.addName("Bob");
        manager.addName("Alice");

        System.out.println("Contains Alice? "
                + manager.containsName("Alice"));

        System.out.println("Contains Charlie? "
                + manager.containsName("Charlie"));

        manager.removeName("Bob");
        manager.removeName("Charlie");

        System.out.println("All student names: "
                + manager.getAllNames());
    }
}