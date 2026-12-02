package com.sudipta.tollbooth.model;

import com.sudipta.tollbooth.exception.InvalidTruckDataException;

public final class Truck implements Vehicle {
    private final String identification;
    private final String make;
    private final int numberOfAxles;
    private final double totalWeightKg;

    public Truck(String identification, String make, int numberOfAxles, double totalWeightKg) {
        if (identification == null || identification.isBlank()) {
            throw new InvalidTruckDataException("Truck identification cannot be blank.");
        }
        if (make == null || make.isBlank()) {
            throw new InvalidTruckDataException("Truck make cannot be blank.");
        }
        if (numberOfAxles <= 0) {
            throw new InvalidTruckDataException("Number of axles must be greater than zero.");
        }
        if (totalWeightKg <= 0) {
            throw new InvalidTruckDataException("Total weight must be greater than zero.");
        }
        this.identification = identification.trim();
        this.make = make.trim();
        this.numberOfAxles = numberOfAxles;
        this.totalWeightKg = totalWeightKg;
    }

    @Override public String getIdentification() { return identification; }
    @Override public String getMake() { return make; }
    @Override public int getNumberOfAxles() { return numberOfAxles; }
    @Override public double getTotalWeightKg() { return totalWeightKg; }
}
