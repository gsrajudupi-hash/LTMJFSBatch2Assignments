package tollbooth;


/**
 * Author 	:10879762
 * Date  	:20 Nov 2026
 * Time 	:12:34:32 pm
 * Project	:TollBoothManagement
 * 
 * Represents a truck passing through the toll booth.
 *
 * Stores the truck identification number, manufacturer,
 * number of axles, and total weight in kilograms.
 *
 */

public final class Truck {

	private final String truckId;
	private final String make;
	private final int axles;
	private final double weight;
	/**
	 * Constructs a Truck object with the given details.
	 *
	 * @param truckId unique identification number of the truck
	 * @param make manufacturer or brand of the truck
	 * @param axles number of axles of the truck
	 * @param weight total weight of the truck in kilograms
	 * @throws InvalidTruckException if the truck details are invalid
	 */
	public Truck(String truckId, String make, int axles, double weight) throws InvalidTruckException {

		if (truckId == null || truckId.trim().isEmpty()) {
			throw new InvalidTruckException("Truck ID cannot be empty");
		}
		if (make == null || make.trim().isEmpty()) {
			throw new InvalidTruckException("Truck make cannot be empty");
		}
		if (axles <= 0) {
			throw new InvalidTruckException("Number of axles must be greater than zero");
		}
		if (!Double.isFinite(weight) || weight <= 0) {
			throw new InvalidTruckException("Weight must be a positive finite number");
		}

		this.truckId = truckId;
		this.make = make;
		this.axles = axles;
		this.weight = weight;
	}

	public String getTruckId() {
		return truckId;
	}

	public String getMake() {
		return make;
	}

	public int getAxles() {
		return axles;
	}

	public double getWeight() {
		return weight;
	}
}