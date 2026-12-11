package StudentManagementSystem;

public class StudentManagementDemo {

	public static void main(String[] args) {

		StudentManager manager = new StudentManager();

		// Add student names
		manager.addName("Alice");
		manager.addName("Bob");
		manager.addName("Alice");

		// Check student names
		System.out.println("Contains Alice? " + manager.containsName("Alice"));

		System.out.println("Contains Charlie? " + manager.containsName("Charlie"));

		// Remove student names
		manager.removeName("Bob");
		manager.removeName("Charlie");

		// Display all names
		manager.displayNames();
	}

}
