package com.example.model;

public class Truck {

    private final String truckId;
    private final String truckMake;
    private final int numberOfAxles;
    private final double totalWeight;

    public Truck(String truckId, String truckMake, int numberOfAxles, double totalWeight) {
        this.truckId = truckId;
        this.truckMake = truckMake;
        this.numberOfAxles = numberOfAxles;
        this.totalWeight = totalWeight;
    }

    public String getTruckId() {
        return truckId;
    }

    public String getTruckMake() {
        return truckMake;
    }

    public int getNumberOfAxles() {
        return numberOfAxles;
    }

    public double getTotalWeight() {
        return totalWeight;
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
}
