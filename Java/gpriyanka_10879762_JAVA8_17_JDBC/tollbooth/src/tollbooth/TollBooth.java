package tollbooth;


/**
 * Author 	:10879762
 * Date  	:20 Nov 2026
 * Time 	:12:35:20 pm
 * Project	:TollBoothManagement

 * Defines the operations performed by a toll booth.
 *
 * Extends TollCalculable to inherit the toll
 * calculation contract.
 *
 * Provides operations to process trucks, display
 * collection totals, and collect toll receipts.
 *
 */

public interface TollBooth extends TollCalculate {

	void processTruck(Truck truck);

	void displayTotals();

	void collectReceipts();
}