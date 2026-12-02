package tollbooth;


/**
 * Author 	:10879762
 * Date  	:20 Nov 2026
 * Time 	:12:35:12 pm
 * Project	:TollBoothManagement
 * 
 * Defines the contract for calculating toll charges.
 *
 * Any class implementing this interface must provide
 * the logic to calculate the toll amount for a truck.
 *
 * Toll calculation depends on the number of axles
 * and total weight of the truck.
 *
 */

public interface TollCalculate {

	//Calculates the toll amount for the specified truck.
	double calculateToll(Truck truck);

}
