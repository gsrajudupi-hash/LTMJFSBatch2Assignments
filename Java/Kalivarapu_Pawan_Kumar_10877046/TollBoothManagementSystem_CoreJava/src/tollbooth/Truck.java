package tollbooth;

import java.util.Objects;

/**
 * Author  : Pawan Kumar
 * Date    : 21-11-2026
 * Time    : 19:33
 * Project : TollBoothManagementSystem
 *
 */
public class Truck {

    private String truckId;

    private String truckMake;

    private int numberOfAxles;

    private int totalWeight;

    public Truck(String truckId, String truckMake, int numberOfAxles, int totalWeight) {
        this.truckId = truckId;
        this.truckMake = truckMake;
        this.numberOfAxles = numberOfAxles;
        this.totalWeight = totalWeight;
    }


    public String getTruckId() {
        return truckId;
    }

    public void setTruckId(String truckId) {
        this.truckId = truckId;
    }

    public String getTruckMake() {
        return truckMake;
    }

    public void setTruckMake(String truckMake) {
        this.truckMake = truckMake;
    }

    public int getNumberOfAxles() {
        return numberOfAxles;
    }

    public void setNumberOfAxles(int numberOfAxles) {
        this.numberOfAxles = numberOfAxles;
    }

    public int getTotalWeight() {
        return totalWeight;
    }

    public void setTotalWeight(int totalWeight) {
        this.totalWeight = totalWeight;
    }

    @Override
    public String toString() {
        return "Truck{" +
                "truckId='" + truckId + '\'' +
                ", truckMake='" + truckMake + '\'' +
                ", numberOfAxles=" + numberOfAxles +
                ", totalWeight=" + totalWeight +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Truck truck = (Truck) o;
        return numberOfAxles == truck.numberOfAxles && totalWeight == truck.totalWeight && Objects.equals(truckId, truck.truckId) && Objects.equals(truckMake, truck.truckMake);
    }

    @Override
    public int hashCode() {
        return Objects.hash(truckId, truckMake, numberOfAxles, totalWeight);
    }
}
