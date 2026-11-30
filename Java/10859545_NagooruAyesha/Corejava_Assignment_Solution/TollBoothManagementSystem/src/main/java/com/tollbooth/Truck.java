package com.tollbooth;

/**
 * Author  : 10859545
 * Date    : 23-11-2026
 * Time    : 09:53
 * Project : Corejava Assignment
 */



public class Truck {

    private final String truckId;
    private final String make;
    private final int numberOfAxles;
    private final double totalWeight;

    public Truck(String truckId, String make,
                 int numberOfAxles, double totalWeight)
            throws InvalidTruckDataException {

        if (truckId == null || truckId.trim().isEmpty()) {
            throw new InvalidTruckDataException(
                    "Truck ID cannot be empty.");
        }

        if (make == null || make.trim().isEmpty()) {
            throw new InvalidTruckDataException(
                    "Truck make cannot be empty.");
        }

        if (numberOfAxles <= 0) {
            throw new InvalidTruckDataException(
                    "Number of axles must be greater than zero.");
        }

        if (totalWeight <= 0) {
            throw new InvalidTruckDataException(
                    "Truck weight must be greater than zero.");
        }

        this.truckId = truckId;
        this.make = make;
        this.numberOfAxles = numberOfAxles;
        this.totalWeight = totalWeight;
    }

    public String getTruckId() {
        return truckId;
    }

    public String getMake() {
        return make;
    }

    public int getNumberOfAxles() {
        return numberOfAxles;
    }

    public double getTotalWeight() {
        return totalWeight;
    }
}
