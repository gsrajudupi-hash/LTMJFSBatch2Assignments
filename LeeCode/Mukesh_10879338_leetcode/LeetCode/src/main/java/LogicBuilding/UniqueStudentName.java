package LogicBuilding;

import java.util.HashSet;
import java.util.Set;

public class UniqueStudentName {

    private final Set<String> names = new HashSet<>();

    public void addName(String name) {
        if (names.add(name)) {
            System.out.println(name + " added successfully.");
        } else {
            System.out.println(name + " already exists.");
        }
    }

    public void removeName(String name) {
        if (names.remove(name)) {
            System.out.println(name + " removed successfully.");
        } else {
            System.out.println(name + " does not exist.");
        }
    }

    public boolean containsName(String name) {
        return names.contains(name);
    }

    public Set<String> getAllNames() {
        return new HashSet<>(names);
    }

    public static void main(String[] args) {
        UniqueStudentName studentNames = new UniqueStudentName();
        studentNames.addName("Alice");
        studentNames.addName("Bob");
        studentNames.addName("Alice"); // Duplicate
        System.out.println("Contains Bob: " + studentNames.containsName("Bob"));
        studentNames.removeName("Bob");
        System.out.println("All names: " + studentNames.getAllNames());
    }
}
