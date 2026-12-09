package logicbuilding.employeemanagementsystem;

public class Manager extends Employee{
    private Developer[] developers;
    private int count=0;

    public Manager(String name, double salary, int count) {
        super(name, salary);
        this.developers = new Developer[count];
    }

    public void addDeveloper(Developer dev){
        if (count < developers.length) {
            developers[count] = dev;
            count++;
        } else {
            throw new IllegalStateException("A manager cannot have more developers than the specified count");
        }
    }


    @Override
    public String getDetails(){
        StringBuilder details = new StringBuilder(super.getDetails());
        details.append(", Managing Developers: ");
        for(Developer dev : developers){
            details.append(System.lineSeparator());
            details.append(dev.getDetails());
        }
        return  details.toString();
    }
}
