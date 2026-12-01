package Tollbooth;

public class TollBoothApplication {
	public static void main(String[] args) {
		TollboothImpl tollbooth = new TollboothImpl();

        Truck t1 = new Truck(
                "T11", 5, "Bajaj", 52699);

        Truck t2 = new Truck(
                "T12", 4, "Tata", 81899);
 
        tollbooth.calculateToll(t1); 
        tollbooth.calculateToll(t2);
        tollbooth.displayTotals();
        tollbooth.collectReceipts();
        tollbooth.displayTotals();

	}
}
