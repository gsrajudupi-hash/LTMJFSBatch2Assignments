package tollbooth;

import java.util.ArrayList;
import java.util.List;

/**
 * Author 	:10879762
 * Date  	:20 Nov 2026
 * Time 	:12:36:18 pm
 * Project	:TollBoothManagement
 *
 * Calculates toll charges based on truck axles and weight.
 * Maintains the total number of trucks and toll receipts
 * since the previous collection.
 *
 */

public class TollBoothImpl implements TollBooth {

	//Toll charge per axle in dollars
	private static final double AXLE_RATE = 5.0;

	//Toll charge per 500 kg weight unit in dollars
	private static final double WEIGHT_RATE = 10.0;

	//Weight unit used for toll calculation in kilograms
	private static final double WEIGHT_UNIT = 500.0;

	private int totalTrucks;
	private double totalReceipts;
	private final List<Truck> trucks;

	public TollBoothImpl() {
		totalTrucks = 0;
		totalReceipts = 0.0;
		trucks = new ArrayList<>();
	}

	/**
	 * Calculates the toll amount for a truck.
	 *
	 * Toll Formula:
	 * Toll = (5 * Number of Axles)
	 *      + (10 * Total Weight / 500)
	 *
	 */
	@Override
	public double calculateToll(Truck truck) {
		double axleCharge = truck.getAxles() * AXLE_RATE;
		double weightUnits = truck.getWeight() / WEIGHT_UNIT;
		double weightCharge = weightUnits * WEIGHT_RATE;
		return axleCharge + weightCharge;
	}

	/**
	 * Processes an arriving truck at the toll booth.
	 *
	 * Calculates the toll amount, increments the truck count,
	 * updates the total receipts, stores the truck information,
	 * and displays the truck arrival details.
	 *
	 */
	@Override
	public void processTruck(Truck truck) {
		double toll = calculateToll(truck);
		totalTrucks++;
		totalReceipts += toll;
		trucks.add(truck);
		System.out.println("========================================");
		System.out.println("             TRUCK ARRIVAL");
		System.out.println("========================================");
		System.out.println("Truck ID       : " + truck.getTruckId());
		System.out.println("Truck Make     : " + truck.getMake());
		System.out.println("Number of Axles: " + truck.getAxles());
		System.out.printf("Total Weight   : %.0f kg%n",
				truck.getWeight());
		System.out.printf("Toll Due       : $%.2f%n", toll);
		System.out.println("========================================");
	}

	/**
	 * Displays the current toll collection totals.
	 *
	 * Shows the total number of trucks processed
	 * and the total receipts collected since the
	 * previous collection.
	 *
	 * This method does not reset the counters.
	 */
	@Override
	public void displayTotals() {
		System.out.println("========================================");
		System.out.println("     TOTALS SINCE LAST COLLECTION");
		System.out.println("========================================");
		System.out.println("Total Trucks   : " + totalTrucks);
		System.out.printf("Total Receipts : $%.2f%n",
				totalReceipts);
		System.out.println("========================================");
	}

	/**
	 * Collects the current toll receipts.
	 *
	 * Displays the number of trucks processed
	 * and the total amount collected.
	 *
	 * Resets the truck count and total receipts
	 * to zero and clears the stored truck collection.
	 */
	@Override
	public void collectReceipts() {
		System.out.println("========================================");
		System.out.println("         COLLECTING RECEIPTS");
		System.out.println("========================================");
		System.out.println("Total Trucks   : " + totalTrucks);
		System.out.printf("Total Receipts : $%.2f%n",
				totalReceipts);
		System.out.println("========================================");
		totalTrucks = 0;
		totalReceipts = 0.0;
		trucks.clear();
		System.out.println("Totals have been reset.");
	}
}