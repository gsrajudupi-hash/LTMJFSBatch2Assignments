package trucktollbooth;
/**
*Author  : 10878263
*Date    : 23 Nov 2026
*Time 	 : 4:59:06 pm
*Project : CoreJavaAssignment
*/

public interface ITollBoothService {
	void calculateToll (Truck truck);
	void displayTotals();
	void collectReceipts();

}
