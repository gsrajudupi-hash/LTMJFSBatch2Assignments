package CoreJavaAssignement;

import java.util.ArrayList;
import java.util.List;

/**
Author : 10852745
date :29 Nov 2026
time : 3:16:46 pm
project: JavaAssignements

*/


public class Toll {
	
	private Integer tollId;
	private String tollName;
    // Vehicles passed through this toll
    private List<Vehicle> vehicles;
	
	
	public Toll(Integer tollId, String tollName) {
		this.tollId = tollId;
		this.tollName = tollName;
	}

	public Toll(Integer tollId, String tollName, Vehicle vehicle) {
	    this.tollId = tollId;
	    this.tollName = tollName;
	    this.vehicles = new ArrayList<>();
	}


	public Integer getTollId() {
		return tollId;
	}



	public void setTollId(Integer tollId) {
		this.tollId = tollId;
	}



	public String getTollName() {
		return tollName;
	}



	public void setTollName(String tollName) {
		this.tollName = tollName;
	}



	   public List<Vehicle> getVehicles() {
	        return vehicles;
	    }

	 public void addVehicle(Vehicle vehicle) {

	        if (vehicle == null) {
	            throw new IllegalArgumentException(
	                    "Vehicle cannot be null"
	            );
	        }

	        if (!vehicles.contains(vehicle)) {
	            vehicles.add(vehicle);
	        }
	    }

	@Override
	public String toString() {
		return "Toll [tollId=" + tollId + ", tollName=" + tollName +  "]";
	}



//	@Override
//	public double calculateWeightedUnits(Vehicle vehicle) {
//		
//		 double weight = vehicle.getWeight();
//
//	        return switch (vehicle.getNoOfAxles()) {
//
//	            case 2 -> weight / 1000.0;//car and light trucks
//	            
//	            case 3 -> weight / 750.0;    //light trucks    
//
//	            case 4 -> weight / 600.0; // medium trucks
//
//	            case 5,6,7,8 -> weight / 500.0; //heavy trucks
//
//	            default -> throw new IllegalArgumentException(
//	                    "Invalid vehicle axle: "
//	                    + vehicle.getNoOfAxles()
//	            );
//	        };
//	    }
//
//
//
//	@Override
//	public double calculateToll(Vehicle vehicle) {
//		
//		if (vehicle.getNoOfAxles() == null ||
//		        vehicle.getNoOfAxles() < 2) {
//
//		        throw new IllegalArgumentException(
//		            "Number of axles must be greater than 0"
//		        );
//		    }
//
//		    double weightedUnits = calculateWeightedUnits(vehicle);
//
//		    if (weightedUnits <= 0) {
//		        throw new IllegalArgumentException(
//		            "Weighted units must be greater than 0"
//		        );
//		    }
//
//		    double axleCharge = 5 * vehicle.getNoOfAxles();
//		    double weightCharge = 10 * weightedUnits;
//
//		    return axleCharge + weightCharge;
//	}



//	@Override
//	public double calculateTotalToll(List<Vehicle> vehicles) throws Exception {
//		
//		
//	    double totalToll = 0;
//
//	    for (Vehicle vehicle : vehicles) {
//	        totalToll += calculateToll(vehicle);
//	    }
//
//	    return totalToll;
//	}

	   // Total amount collected specifically by THIS toll
//	@Override
//    public double calculateTotalAmountByToll(
//            List<Vehicle> vehicles) {
//
//        double totalAmount = 0.0;
//
//        for (Vehicle vehicle : vehicles) {
//
//            for (Toll toll : vehicle.getTollList()) {
//
//                if (this.tollId.equals(toll.getTollId())) {
//
//                    totalAmount +=
//                            toll.calculateToll(vehicle);
//                }
//            }
//        }
//
//        return totalAmount;
//    }


    // Number of vehicles passed through THIS toll
	//@Override
//	public int calculateTotalVehicles(List<Vehicle> vehicles) {
//
//        int count = 0;
//
//        for (Vehicle vehicle : vehicles) {
//
//            for (Toll toll : vehicle.getTollList()) {
//
//                if (this.tollId.equals(toll.getTollId())) {
//                    count++;
//                }
//            }
//        }
//
//        return count;
//    }


    // Number of trucks passed through THIS toll
//	@Override
//    public int getTruckCount(List<Vehicle> vehicles) {
//
//        int count = 0;
//
//        for (Vehicle vehicle : vehicles) {
//
//            if (vehicle instanceof Truck) {
//
//                for (Toll toll : vehicle.getTollList()) {
//
//                    if (this.tollId.equals(toll.getTollId())) {
//                        count++;
//                    }
//                }
//            }
//        }
//
//        return count;
//    }


    // Print receipt
//    public void sendTollReceipt(Vehicle vehicle) {
//
//        double weightedUnits =
//                calculateWeightedUnits(vehicle);
//
//        double axleCharge =
//                5 * vehicle.getNoOfAxles();
//
//        double weightCharge =
//                10 * weightedUnits;
//
//        double totalToll =
//                calculateToll(vehicle);
//
//        System.out.println();
//        System.out.println("======== TOLL RECEIPT ========");
//
//        System.out.println(
//                "Toll ID        : " + tollId
//        );
//
//        System.out.println(
//                "Toll Name      : " + tollName
//        );
//
//        System.out.println(
//                "Vehicle ID     : "
//                + vehicle.getVehicleId()
//        );
//
//        System.out.println(
//                "Vehicle Name   : "
//                + vehicle.getVehicleName()
//        );
//
//        System.out.println(
//                "Vehicle Model  : "
//                + vehicle.getVehicleModel()
//        );
//
//        System.out.println(
//                "No. of Axles   : "
//                + vehicle.getNoOfAxles()
//        );
//
//        System.out.println(
//                "Weight         : "
//                + vehicle.getWeight()
//        );
//
//        System.out.println(
//                "Weighted Units : "
//                + weightedUnits
//        );
//
//        System.out.println(
//                "Axle Charge    : "
//                + axleCharge
//        );
//
//        System.out.println(
//                "Weight Charge  : "
//                + weightCharge
//        );
//
//        System.out.println("------------------------------");
//
//        System.out.println(
//                "Total Toll     : "
//                + totalToll
//        );
//
//        System.out.println("==============================");
//    }

	//@Override
//	public Vehicle findVehicle(
//	        List<Vehicle> vehicles,
//	        int vehicleId) {
//
//	    for (Vehicle vehicle : vehicles) {
//
//	        if (vehicle.getVehicleId().equals(vehicleId)) {
//	            return vehicle;
//	        }
//	    }
//
//	    return null;
//	}
	
	
//	@Override
//	public Toll findToll(
//	        List<Toll> tolls,
//	        int tollId) {
//
//	    for (Toll toll : tolls) {
//
//	        if (toll.getTollId().equals(tollId)) {
//	            return toll;
//	        }
//	    }
//
//	    return null;
//	}


	
	
	

}

