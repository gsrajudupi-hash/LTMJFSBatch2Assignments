package CoreJavaAssignement;

/**
Author : 10852745
date :29 Nov 2026
time : 5:38:29 pm
project: JavaAssignements

*/

public class Truck extends Vehicle{
	
	 private TruckType truckType;


	public Truck(Integer vehicleId, String vehicleName, String vehicleModel, Integer noOfAxles, double weight,TruckType truckType) {
		super(vehicleId, vehicleName, vehicleModel, noOfAxles, weight);
		 this.truckType = truckType;
		
	}

	public TruckType getTruckType() {
		return truckType;
	}

	public void setTruckType(TruckType truckType) {
		this.truckType = truckType;
	}
	
	

}



