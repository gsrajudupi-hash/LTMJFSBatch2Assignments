package com.sudipta.tollbooth.service;

import com.sudipta.tollbooth.model.Vehicle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class HighwayTollBooth implements TollBooth {
    public static final double CHARGE_PER_AXLE = 5.0;
    public static final double CHARGE_PER_500_KG = 10.0;
    public static final double WEIGHT_UNIT_KG = 500.0;

    private int totalTrucks;
    private double totalReceipts;
    private final List<Vehicle> processedVehicles = new ArrayList<>();

    @Override
    public double calculateToll(Vehicle vehicle) {
        Objects.requireNonNull(vehicle, "Vehicle cannot be null.");
        double axleCharge = vehicle.getNumberOfAxles() * CHARGE_PER_AXLE;
        double weightUnits = Math.floor(vehicle.getTotalWeightKg() / WEIGHT_UNIT_KG);
        return axleCharge + weightUnits * CHARGE_PER_500_KG;
    }

    @Override
    public double processArrival(Vehicle vehicle) {
        double toll = calculateToll(vehicle);
        totalTrucks++;
        totalReceipts += toll;
        processedVehicles.add(vehicle);
        printArrival(vehicle, toll);
        return toll;
    }

    private void printArrival(Vehicle vehicle, double toll) {
        System.out.println("========================================");
        System.out.println("             TRUCK ARRIVAL");
        System.out.println("========================================");
        System.out.printf("Truck ID       : %s%n", vehicle.getIdentification());
        System.out.printf("Truck Make     : %s%n", vehicle.getMake());
        System.out.printf("Number of Axles: %d%n", vehicle.getNumberOfAxles());
        System.out.printf("Total Weight   : %.0f kg%n", vehicle.getTotalWeightKg());
        System.out.printf("Toll Due       : $%.2f%n", toll);
        System.out.println("========================================");
    }

    @Override
    public void displayTotals() {
        System.out.println("========================================");
        System.out.println("      TOTALS SINCE LAST COLLECTION");
        System.out.println("========================================");
        System.out.printf("Total Trucks   : %d%n", totalTrucks);
        System.out.printf("Total Receipts : $%.2f%n", totalReceipts);
        System.out.println("========================================");
    }

    @Override
    public void collectReceipts() {
        System.out.println("========================================");
        System.out.println("          COLLECTING RECEIPTS");
        System.out.println("========================================");
        System.out.printf("Total Trucks   : %d%n", totalTrucks);
        System.out.printf("Total Receipts : $%.2f%n", totalReceipts);
        System.out.println("========================================");
        totalTrucks = 0;
        totalReceipts = 0.0;
        processedVehicles.clear();
        System.out.println("Totals have been reset.");
    }

    @Override public int getTotalTrucks() { return totalTrucks; }
    @Override public double getTotalReceipts() { return totalReceipts; }
    public List<Vehicle> getProcessedVehicles() { return Collections.unmodifiableList(processedVehicles); }
}
