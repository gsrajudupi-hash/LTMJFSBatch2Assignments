package logicbuilding.EmployeeMgmtSystem;

public class EmployeeMain {

    public static void main(String[] args) {

        // Create manager
        Manager manager =
                new Manager("Alice", 90000, 2);

        // Create developers
        Developer dev1 =
                new Developer("Bob", 70000, "Java");

        Developer dev2 =
                new Developer("Charlie", 75000, "Python");

        // Add developers to manager
        manager.addDeveloper(dev1);
        manager.addDeveloper(dev2);

        // Print manager details
        System.out.println(manager.getDetails());
    }
}