package employeemanagementsystem;

public class Developer extends Employee {

	    String programmingLanguage;

	    public Developer(String name, double salary, String programmingLanguage) {
	        super(name, salary);
	        this.programmingLanguage = programmingLanguage;
	    }

	    @Override
	    public String getDetails() {
	        return super.getDetails() +
	               ", Programming Language: " + programmingLanguage;
	    }
	
}
