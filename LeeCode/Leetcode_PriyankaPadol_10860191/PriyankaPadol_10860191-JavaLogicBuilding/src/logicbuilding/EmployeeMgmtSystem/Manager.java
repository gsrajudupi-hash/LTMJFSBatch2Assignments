package logicbuilding.EmployeeMgmtSystem;

public class Manager extends Employee {

    private Developer[] developers;
    private int developerCount;

    public Manager(String name,
                   double salary,
                   int numberOfDevelopers) {

        super(name, salary);

        developers = new Developer[numberOfDevelopers];

        developerCount = 0;
    }

    public void addDeveloper(Developer developer) {

        if (developerCount < developers.length) {

            developers[developerCount] = developer;

            developerCount++;
        }
    }

    @Override
    public String getDetails() {

        String details = super.getDetails()
                + ", Managing Developers:\n";

        for (int i = 0; i < developerCount; i++) {

            details = details
                    + "  "
                    + developers[i].getDetails()
                    + "\n";
        }

        return details;
    }
}