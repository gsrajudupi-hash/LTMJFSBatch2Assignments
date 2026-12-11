package employeemanagementsystem;

public class Manager extends Employee {

	Developer[] developers;
	int count = 0;

	public Manager(String name, double salary, int size) {
		super(name, salary);
		developers = new Developer[size];
	}

	public void addDeveloper(Developer developer) {

		if (count < developers.length) {
			developers[count] = developer;
			count++;
		} else {
			System.out.println("Cannot add more developers");
		}
	}

	@Override
	public String getDetails() {

		String details = super.getDetails() + ", Managing Developers:\n";

		for (int i = 0; i < count; i++) {
			details += developers[i].getDetails() + "\n";
		}

		return details;
	}

}
