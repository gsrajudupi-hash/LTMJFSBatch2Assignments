package CoreJavaAssignement;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

/**
 * Author : 10852745 date :27 Nov 2026 time : 10:17:30 am project:
 * JavaAssignements
 * 
 */

class Truck1 {

	public static int truckCount = 0;

	private static double totalTollReceipt = 0;

	private Integer truckIdentification;

	private String truckName;

	private Integer noOfAxles;

	private double totalWeight;

	public Truck1(Integer truckIdentification, String truckName, Integer noOfAxles, double totalWeight) {
		super();
		this.truckIdentification = truckIdentification;
		this.truckName = truckName;
		this.noOfAxles = noOfAxles;
		this.totalWeight = totalWeight;
		truckCount++;
	}

	public Integer getTruckIdentification() {
		return truckIdentification;
	}

	public void setTruckIdentification(Integer truckIdentification) {
		this.truckIdentification = truckIdentification;
	}

	public String getTruckName() {
		return truckName;
	}

	public void setTruckName(String truckName) {
		this.truckName = truckName;
	}

	public double getTotalWeight() {
		return totalWeight;
	}

	public void setTotalWeight(double totalWeight) {
		this.totalWeight = totalWeight;
	}

	public Integer getNoOfAxles() {
		return noOfAxles;
	}

	public void setNoOfAxles(Integer noOfAxles) {
		this.noOfAxles = noOfAxles;
	}

	public double truckWeightedUnits() {
		double weightedUnits = this.totalWeight / 500;
		return weightedUnits;
	}

	public static int getTruckCount() {
		return truckCount;
	}

	@Override
	public String toString() {
		return "Truck [truckIdentification=" + truckIdentification + ", truckName=" + truckName + ", totalWeight="
				+ totalWeight + "]";
	}

	public double calculateToll() {
		double trucktoll = (5 * this.getNoOfAxles()) + this.truckWeightedUnits() + (10 * this.truckWeightedUnits());
		return trucktoll;
	}

	public void trucktollReceipt() {
		System.out.println(" Axle charge per truck: " + 5 * this.noOfAxles);
		System.out.println(" Weighted Units: " + this.truckWeightedUnits());
		System.out.println(" Weight Charge: " + 10 * this.truckWeightedUnits());
		System.out.println(" Total toll : " + this.calculateToll());

	}

	public double collectToll() {
		double toll = calculateToll();
		totalTollReceipt += toll;
		return toll;

	}

	public static double getTotalTollReceipt() {
		return totalTollReceipt;
	}

}

//Truck1 t1 = new Truck1(101, "Ashok leyland", 4, 5000);
//System.out.println("Truck entered the toll : " + t1.getTruckName());
//System.out.println("receipt received for truck1 before passing : " +   t1.calculateToll());
//System.out.println("Collect Toll fee for truck1 at the time of passing of toll : " + t1.collectToll());
//System.out.println(t1.getTruckName() + " successfully passed after paying the toll amount");
//
//Truck1 t2 = new Truck1(102, "Mahindra", 6, 6000);
//System.out.println("Truck entered the toll : " + t2.getTruckName());
//System.out.println("receipt received for truck2 before passing : " +   t2.calculateToll());
//System.out.println("Collect Toll fee for truck2 at the time of passing of toll : " + t2.collectToll());
//System.out.println(t2.getTruckName() + " successfully passed after paying the toll amount");
//
//
//Truck1 t3 = new Truck1(103, "TATA", 8, 7000);
//System.out.println("Truck entered the toll : " + t3.getTruckName());
//System.out.println("receipt received for truck3 before passing : " +   t3.calculateToll());
//System.out.println("Collect Toll fee for truck3 at the time of passing of toll : " + t3.collectToll());
//System.out.println(t3.getTruckName() + " successfully passed after paying the toll amount");
//
//System.out.println("Total trucks: " + Truck1.getTruckCount());
//System.out.println("Total toll receipt: " + Truck1.getTotalTollReceipt());
//

public class TollBoothManagementSystem implements TollCalculator {

	static  List<Vehicle> vehicles; 
    static  List<Toll> tolls; 
    static  Scanner scanner;
    
    public TollBoothManagementSystem() {

        scanner = new Scanner(System.in);
        vehicles = new ArrayList<>();
        tolls = new ArrayList<>();
    }

   
	public static void main(String[] args) {
		
        
        TollBoothManagementSystem system =
                new TollBoothManagementSystem();

        int choice = -1;

        do {
        	System.out.println();
            System.out.println(
                    "===== TOLL BOOTH MANAGEMENT SYSTEM ====="
            );

            System.out.println("1. Create Truck");
            System.out.println("2. Create Toll");
            System.out.println("3. Add Vehicle to Toll");
            System.out.println("4. Calculate Weighted Units");
            System.out.println("5. Calculate Toll for Vehicle");
            System.out.println("6. Total Toll Paid by Each Vehicle");
            System.out.println("7. Total Toll Amount Collected");
            System.out.println("8. Total Truck Count");
            System.out.println("9. Send Toll Receipt");
            System.out.println("10. Display Vehicles");
            System.out.println("11. Display Tolls");
            System.out.println("0. Exit");

            try {
                System.out.print("Enter choice: ");

                choice = Integer.parseInt(
                        scanner.nextLine().trim()
                );

                switch (choice) {

                case 1 -> system.createTruck();

                case 2 -> system.createToll();

                case 3 -> system.addVehicleToToll();

                case 4 -> system.displayWeightedUnits();

                case 5 -> system.displayTollForVehicle();

                case 6 -> system.displayTotalTollPerVehicle();

                case 7 -> system.displayTotalAmountByToll();

                case 8 -> system.displayTruckCountByToll();

                case 9 -> system.sendTollReceipt();

                case 10 -> system.displayVehicles();

                case 11 -> system.displayTolls();

                case 0 -> System.out.println(
                        "Exiting Toll Booth Management System."
                );

                default -> System.out.println(
                        "Invalid option. Enter 0 to 11."
                );
            }

            } catch (NumberFormatException exception) {

                System.out.println(
                        "Enter a valid numeric value."
                );

            } catch (IllegalArgumentException exception) {

                System.out.println(
                        "Error: " + exception.getMessage()
                );

            } catch (Exception exception) {

                System.out.println(
                        "Unexpected error: "
                                + exception.getMessage()
                );
            }

        } while (choice != 0);

        scanner.close();
	}
	
    // Option 1
    private void createTruck()throws Exception {

        System.out.print("Vehicle ID: ");
        int vehicleId = Integer.parseInt(
                scanner.nextLine().trim()
        );

        if (findVehicle(vehicles, vehicleId) != null) {
            throw new IllegalArgumentException(
                    "Vehicle ID already exists: " + vehicleId
            );
        }

        System.out.print("Truck Name: ");
        String vehicleName =
                scanner.nextLine().trim();

        System.out.print("Truck Model: ");
        String vehicleModel =
                scanner.nextLine().trim();

        System.out.print("Number of Axles: ");
        int noOfAxles = Integer.parseInt(
                scanner.nextLine().trim()
        );

        System.out.print("Weight: ");
        double weight = Double.parseDouble(
                scanner.nextLine().trim()
        );

        System.out.print(
                "Truck Type (LIGHT/MEDIUM/HEAVY): "
        );

        TruckType truckType = TruckType.valueOf(
                scanner.nextLine()
                        .trim()
                        .toUpperCase()
        );

        validateTruck(
                noOfAxles,
                weight,
                truckType
        );

        Truck truck = new Truck(
                vehicleId,
                vehicleName,
                vehicleModel,
                noOfAxles,
                weight,
                truckType
        );

        vehicles.add(truck);

        System.out.println(
                "Truck created successfully."
        );
    }
	
    private void validateTruck(
            int noOfAxles,
            double weight,
            TruckType truckType) {

        if (weight <= 0) {
            throw new IllegalArgumentException(
                    "Weight must be greater than 0"
            );
        }

        if (noOfAxles < 2 || noOfAxles > 8) {
            throw new IllegalArgumentException(
                    "Axles must be between 2 and 8"
            );
        }

        boolean validTruckType =
                switch (truckType) {

                    case LIGHT ->
                            noOfAxles == 2
                                    || noOfAxles == 3;

                    case MEDIUM ->
                            noOfAxles == 4;

                    case HEAVY ->
                            noOfAxles >= 5
                                    && noOfAxles <= 8;
                };

        if (!validTruckType) {
            throw new IllegalArgumentException(
                    "Truck type does not match axle count"
            );
        }
    }
    
    
 // Option 2
    private void createToll() {

        System.out.print("Toll ID: ");
        int tollId = Integer.parseInt(
                scanner.nextLine().trim()
        );

        if (findToll(tolls, tollId) != null) {
            throw new IllegalArgumentException(
                    "Toll ID already exists: " + tollId
            );
        }

        System.out.print("Toll Name: ");
        String tollName =
                scanner.nextLine().trim();

        Toll toll = new Toll(
                tollId,
                tollName
        );

        tolls.add(toll);

        System.out.println(
                "Toll created successfully."
        );
    }
    
    // Option 3
    private void addVehicleToToll() {

        if (vehicles.isEmpty()) {
            throw new IllegalArgumentException(
                    "No vehicles available"
            );
        }

        if (tolls.isEmpty()) {
            throw new IllegalArgumentException(
                    "No tolls available"
            );
        }

        System.out.print("Vehicle ID: ");
        int vehicleId = Integer.parseInt(
                scanner.nextLine().trim()
        );

        System.out.print("Toll ID: ");
        int tollId = Integer.parseInt(
                scanner.nextLine().trim()
        );

        Vehicle vehicle = findVehicle(
                vehicles,
                vehicleId
        );

        Toll selectedToll = findToll(
                tolls,
                tollId
        );

        if (vehicle == null) {
            throw new IllegalArgumentException(
                    "Vehicle not found: " + vehicleId
            );
        }

        if (selectedToll == null) {
            throw new IllegalArgumentException(
                    "Toll not found: " + tollId
            );
        }

        selectedToll.addVehicle(vehicle);

        System.out.println(
                vehicle.getVehicleName()
                + " added to "
                + selectedToll.getTollName()
        );
    }
    
	@Override
	public double calculateTollByVehicle(Vehicle vehicle) {

		double weightedUnits = calculateWeightedUnits(vehicle);

		double axleCharge = 5 * vehicle.getNoOfAxles();

		double weightCharge = 10 * weightedUnits;

		return axleCharge + weightCharge;
	}

	@Override
	public double calculateTotalTollAmount(
	        Toll toll) {

		double totalAmount = 0.0;

	    for (Vehicle vehicle : toll.getVehicles()) {

	        totalAmount +=
	                calculateTollByVehicle(vehicle);
	    }

	    return totalAmount;
	}

//	@Override
//	public Integer getTotalTruckCount(List<Vehicle> vehicles) {
//
//		int count = 0;
//
//		for (Vehicle vehicle : vehicles) {
//
//			if (vehicle instanceof Truck) {
//				count++;
//			}
//		}
//
//		return count;
//	}
//	
	 @Override
	   public Integer getTruckCount(
	        Toll selectedToll,
	        List<Vehicle> vehicles) {

	    if (selectedToll == null) {
	        throw new IllegalArgumentException(
	                "Toll not found"
	        );
	    }

	    int count = 0;

	    for (Vehicle vehicle : selectedToll.getVehicles()) {

	        if (vehicle instanceof Truck) {
	            count++;
	        }
	    }

	    return count;
	}


	@Override
	    public Vehicle findVehicle(
	            List<Vehicle> vehicles,
	            int vehicleId) {

	        for (Vehicle vehicle : vehicles) {

	            if (vehicle.getVehicleId()
	                    .equals(vehicleId)) {
	                return vehicle;
	            }
	        }

	        return null;
	    }


	

	@Override
	 public double calculateWeightedUnits(
	            Vehicle vehicle) {

	        if (vehicle == null) {
	            throw new IllegalArgumentException(
	                    "Vehicle cannot be null"
	            );
	        }

	        if (vehicle.getWeight() <= 0) {
	            throw new IllegalArgumentException(
	                    "Weight must be greater than 0"
	            );
	        }

	        double weight =
	                vehicle.getWeight();

	        return switch (vehicle.getNoOfAxles()) {

	            case 2 ->
	                    weight / 1000.0;

	            case 3 ->
	                    weight / 750.0;

	            case 4 ->
	                    weight / 600.0;

	            case 5, 6, 7, 8 ->
	                    weight / 500.0;

	            default ->
	                    throw new IllegalArgumentException(
	                            "Invalid number of axles"
	                    );
	        };
	    }

	 @Override
	    public Toll findToll(
	            List<Toll> tolls,
	            int tollId) {

	        for (Toll toll : tolls) {

	            if (toll.getTollId()
	                    .equals(tollId)) {

	                return toll;
	            }
	        }

	        return null;
	    }
	 
	   private Vehicle readVehicle() {

	        System.out.print("Vehicle ID: ");

	        int vehicleId = Integer.parseInt(
	                scanner.nextLine().trim()
	        );

	        Vehicle vehicle = findVehicle(
	                vehicles,
	                vehicleId
	        );

	        if (vehicle == null) {
	            throw new IllegalArgumentException(
	                    "Vehicle not found: " + vehicleId
	            );
	        }

	        return vehicle;
	    }

	    private Toll readToll() {

	        System.out.print("Toll ID: ");

	        int tollId = Integer.parseInt(
	                scanner.nextLine().trim()
	        );

	        Toll toll = findToll(
	                tolls,
	                tollId
	        );

	        if (toll == null) {
	            throw new IllegalArgumentException(
	                    "Toll not found: " + tollId
	            );
	        }

	        return toll;
	    }

	    public void validateVehicle(
	            Vehicle vehicle) {

	        if (vehicle == null) {
	            throw new IllegalArgumentException(
	                    "Vehicle cannot be null"
	            );
	        }

	        if (vehicle.getNoOfAxles() == null) {
	            throw new IllegalArgumentException(
	                    "Number of axles cannot be null"
	            );
	        }

	        if (vehicle.getWeight() <= 0) {
	            throw new IllegalArgumentException(
	                    "Weight must be greater than 0"
	            );
	        }
	    }
	    
	    // Option 12
	    private void displayTolls() {

	        if (tolls.isEmpty()) {
	            System.out.println(
	                    "No tolls available."
	            );
	            return;
	        }

	        for (Toll toll : tolls) {
	            System.out.println(toll);
	        }
	    }
	    
	    private void displayVehicles() {

	        if (vehicles.isEmpty()) {
	            System.out.println(
	                    "No vehicles available."
	            );
	            return;
	        }

	        for (Vehicle vehicle : vehicles) {

	            System.out.println(vehicle);

	            if (vehicle instanceof Truck truck) {

	                System.out.println(
	                        "Truck Type = "
	                                + truck.getTruckType()
	                );
	            }
	        }
	    }
	    
	    // Option 10
	    private void sendTollReceipt() {

	        System.out.print("Enter Vehicle ID: ");
	        int vehicleId = Integer.parseInt(
	                scanner.nextLine().trim()
	        );

	        System.out.print("Enter Toll ID: ");
	        int tollId = Integer.parseInt(
	                scanner.nextLine().trim()
	        );

	        Vehicle vehicle = findVehicle(
	                vehicles,
	                vehicleId
	        );

	        Toll toll = findToll(
	                tolls,
	                tollId
	        );

	        if (vehicle == null) {
	            throw new IllegalArgumentException(
	                    "Vehicle not found: " + vehicleId
	            );
	        }

	        if (toll == null) {
	            throw new IllegalArgumentException(
	                    "Toll not found: " + tollId
	            );
	        }

	        if (!toll.getVehicles().contains(vehicle)) {
	            throw new IllegalArgumentException(
	                    "Vehicle has not passed through this toll"
	            );
	        }

	        double weightedUnits =
	                calculateWeightedUnits(vehicle);

	        double axleCharge =
	                5 * vehicle.getNoOfAxles();

	        double weightCharge =
	                10 * weightedUnits;

	        double totalAmount =
	                calculateTollByVehicle(vehicle);

	        System.out.println();
	        System.out.println("======== TOLL RECEIPT ========");
	        System.out.println("Toll ID        : " + toll.getTollId());
	        System.out.println("Toll Name      : " + toll.getTollName());
	        System.out.println("Vehicle ID     : " + vehicle.getVehicleId());
	        System.out.println("Vehicle Name   : " + vehicle.getVehicleName());
	        System.out.println("Vehicle Model  : " + vehicle.getVehicleModel());
	        System.out.println("No. of Axles   : " + vehicle.getNoOfAxles());
	        System.out.println("Weight         : " + vehicle.getWeight());
	        System.out.println("Weighted Units : " + weightedUnits);
	        System.out.println("Axle Charge    : " + axleCharge);
	        System.out.println("Weight Charge  : " + weightCharge);
	        System.out.println("------------------------------");
	        System.out.println("Total Toll     : " + totalAmount);
	        System.out.println("==============================");
	    }
	    // Option 9
	    private void displayTruckCountByToll() {

	        Toll toll = readToll();

	        int count = getTruckCount(
	                toll,
	                vehicles
	        );

	        System.out.println(
	                toll.getTollName()
	                        + " | Truck Count = "
	                        + count
	        );
	    }
	    //option7
	    private void displayTotalAmountByToll() {

	        Toll toll = readToll();

	        double totalAmount =
	                calculateTotalTollAmount(toll);

	        System.out.println(
	                toll.getTollName()
	                + " | Total Collection = "
	                + totalAmount
	        );
	    }
	    private void displayTotalTollPerVehicle() {

	        if (vehicles.isEmpty()) {
	            System.out.println("No vehicles available.");
	            return;
	        }

	        if (tolls.isEmpty()) {
	            System.out.println("No tolls available.");
	            return;
	        }

	        for (Vehicle vehicle : vehicles) {

	            double totalAmount = 0.0;

	            for (Toll toll : tolls) {

	                if (toll.getVehicles().contains(vehicle)) {

	                    totalAmount +=
	                            calculateTollByVehicle(vehicle);
	                }
	            }

	            System.out.println(
	                    vehicle.getVehicleName()
	                    + " | Total Toll Paid = "
	                    + totalAmount
	            );
	        }
	    }

	    private void displayTollForVehicle() {

	        Vehicle vehicle = readVehicle();

	        double weightedUnits =
	                calculateWeightedUnits(vehicle);

	        double axleCharge =
	                5 * vehicle.getNoOfAxles();

	        double weightCharge =
	                10 * weightedUnits;

	        double tollAmount =
	                calculateTollByVehicle(vehicle);

	        System.out.println();
	        System.out.println("===== TOLL CALCULATION =====");

	        System.out.println(
	                "Vehicle ID     : "
	                + vehicle.getVehicleId()
	        );

	        System.out.println(
	                "Vehicle Name   : "
	                + vehicle.getVehicleName()
	        );

	        System.out.println(
	                "Vehicle Model  : "
	                + vehicle.getVehicleModel()
	        );

	        System.out.println(
	                "Axles          : "
	                + vehicle.getNoOfAxles()
	        );

	        System.out.println(
	                "Weight         : "
	                + vehicle.getWeight()
	        );

	        System.out.println(
	                "Weighted Units : "
	                + weightedUnits
	        );

	        System.out.println(
	                "Axle Charge    : "
	                + axleCharge
	        );

	        System.out.println(
	                "Weight Charge  : "
	                + weightCharge
	        );

	        System.out.println(
	                "Total Toll     : "
	                + tollAmount
	        );
	    }
	    
	    private void displayWeightedUnits() {

	        Vehicle vehicle = readVehicle();

	        double weightedUnits =
	                calculateWeightedUnits(vehicle);

	        System.out.println(
	                "Vehicle Name   : " + vehicle.getVehicleName()
	        );

	        System.out.println(
	                "Weighted Units : " + weightedUnits
	        );
	    }
}
