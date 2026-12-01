package Tollbooth;

public class Truck {
	private String truckId;
    private int weight;
    private String make;
    private int axles;
    
	public Truck(String truckId, int weight, String make, int axles) {
		super();
		this.truckId = truckId;
		this.weight = weight;
		this.make = make;
		this.axles = axles;
	}
	
	public String getTruckId() {
		return truckId;
	}
	public void setTruckId(String truckId) {
		this.truckId = truckId;
	}
	public int getWeight() {
		return weight;
	}
	public void setWeight(int weight) {
		this.weight = weight;
	}
	public String getMake() {
		return make;
	}
	public void setMake(String make) {
		this.make = make;
	}
	public int getAxles() {
		return axles;
	}
	public void setAxles(int axles) {
		this.axles = axles;
	}

	@Override
	public String toString() {
		return "Truck [truckId=" + truckId + ", weight=" + weight + ", make=" + make + ", axles=" + axles + "]";
	}

    
}