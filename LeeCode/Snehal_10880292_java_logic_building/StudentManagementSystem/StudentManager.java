package StudentManagementSystem;

import java.util.HashSet;

public class StudentManager {

	HashSet<String> names = new HashSet<>();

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
		return names.contains(name);
	}

	public void displayNames() {
		System.out.println("All student names: " + names);
	}

}
