package logicbuilding.UniqueStudentNames;

public class StudentNameMain {

    public static void main(String[] args) {

        StudentNameManager manager =
                new StudentNameManager();

        // Add names
        manager.addName("Alice");
        manager.addName("Bob");

        // Try adding duplicate
        manager.addName("Alice");

        // Check names
        System.out.println(
                "Contains Alice? "
                + manager.containsName("Alice")
        );

        System.out.println(
                "Contains Charlie? "
                + manager.containsName("Charlie")
        );

        // Remove existing name
        manager.removeName("Bob");

        // Try removing non-existing name
        manager.removeName("Charlie");

        // Print all names
        System.out.println(
                "All student names: "
                + manager.getAllNames()
        );
    }
}