package CoreJavaAssignement;

import java.util.ArrayList;
import java.util.List;

/**
Author : 10852745
date :29 Nov 2026
time : 2:31:58 pm
project: JavaAssignements

Creating class called vehicle

*/


public class Vehicle {
	
	private Integer vehicleId; 
	
	private String vehicleName; 
	
	private String vehicleModel; 
	
	private Integer noOfAxles;
	
	private double weight;
	

	public Vehicle(Integer vehicleId, String vehicleName, String vehicleModel, Integer noOfAxles, double weight) {
		super();
		this.vehicleId = vehicleId;
		this.vehicleName = vehicleName;
		this.vehicleModel = vehicleModel;
		this.noOfAxles = noOfAxles;
		this.weight = weight;
	}


	public Integer getVehicleId() {
		return vehicleId;
	}

	public void setVehicleId(Integer vehicleId) {
		this.vehicleId = vehicleId;
	}

	public String getVehicleName() {
		return vehicleName;
	}

	public void setVehicleName(String vehicleName) {
		this.vehicleName = vehicleName;
	}

	public String getVehicleModel() {
		return vehicleModel;
	}

	public void setVehicleModel(String vehicleModel) {
		this.vehicleModel = vehicleModel;
	}


	public Integer getNoOfAxles() {
		return noOfAxles;
	}

	public void setNoOfAxles(Integer noOfAxles) {
		this.noOfAxles = noOfAxles;
	}

	public double getWeight() {
		return weight;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	
	@Override
	public String toString() {
		return "Vehicle [vehicleId=" + vehicleId + ", vehicleName=" + vehicleName + ", vehicleModel=" + vehicleModel
				 + ", noOfAxles=" + noOfAxles + "]";
	}
	
	
	

}


