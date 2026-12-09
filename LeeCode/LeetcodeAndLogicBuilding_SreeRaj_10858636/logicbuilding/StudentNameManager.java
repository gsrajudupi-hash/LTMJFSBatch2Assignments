package logicbuilding;

import java.util.HashSet;
import java.util.Set;

public class StudentNameManager {
    private final Set<String> names = new HashSet<>();

    public void addName(String name) {
        if (names.add(name)) {
            System.out.println("Added name: " + name);
        } else {
            System.out.println("Name already exists: " + name);
        }
    }

    public void removeName(String name) {
        if (names.remove(name)) {
            System.out.println("Removed name: " + name);
        } else {
            System.out.println("Name not found: " + name);
        }
    }

    public boolean containsName(String name) {
        boolean present = names.contains(name);
        System.out.println(present ? "Name present: " + name : "Name not found: " + name);
        return present;
    }

    public static void main(String[] args) {
        StudentNameManager manager = new StudentNameManager();
        manager.addName("Alice");
        manager.addName("Bob");
        manager.addName("Alice");
        manager.removeName("Bob");
        manager.removeName("Charlie");
        manager.containsName("Alice");
        manager.containsName("Bob");
    }
}
