package com.tollbooth;

import java.util.ArrayList;
import java.util.List;
 
public class TollBooth implements TollCalculator {
 
    // Fixed toll rates
    private final double AXLE_RATE = 5.0;
    private final double WEIGHT_RATE = 10.0;
    private final int WEIGHT_UNIT = 500;
 
    // Maintain truck details
    private List<Truck> trucks = new ArrayList<>();
 
    // Maintain totals
    private int totalTrucks = 0;
    private double totalReceipts = 0.0;
 
    // Calculate toll
    @Override
    public double calculateToll(Truck truck) {
 
        if (truck == null) {
            throw new IllegalArgumentException("Truck cannot be null");
        }
 
        double axleCharge =
                truck.getNumberOfAxles() * AXLE_RATE;
 
        double weightUnits =
                truck.getTotalWeight() / WEIGHT_UNIT;
 
        double weightCharge =
                weightUnits * WEIGHT_RATE;
 
        return axleCharge + weightCharge;
    }
 
    // Process arriving truck
    public void processTruck(Truck truck) {
 
        if (truck.getNumberOfAxles() <= 0 ||
                truck.getTotalWeight() <= 0) {
            throw new IllegalArgumentException(
                    "Invalid truck details");
        }
 
        double toll = calculateToll(truck);
 
        trucks.add(truck);
 
        totalTrucks++;
        totalReceipts += toll;
 
        System.out.println("\n========== TRUCK ARRIVAL ==========");
        System.out.println("Truck ID       : " + truck.getTruckId());
        System.out.println("Truck Make     : " + truck.getTruckMake());
        System.out.println("Number of Axles: " + truck.getNumberOfAxles());
        System.out.println("Total Weight   : " + truck.getTotalWeight() + " kg");
        System.out.printf("Toll Due       : $%.2f%n", toll);
        System.out.println("===================================");
    }
 
    // Display current totals
    public void displayTotals() {
 
        System.out.println("\n===== TOTALS SINCE LAST COLLECTION =====");
        System.out.println("Total Trucks   : " + totalTrucks);
        System.out.printf("Total Receipts : $%.2f%n", totalReceipts);
        System.out.println("========================================");
    }
 
    // Collect receipts and reset totals
    public void collectReceipts() {
 
        System.out.println("\n========== COLLECTING RECEIPTS ==========");
        System.out.println("Total Trucks   : " + totalTrucks);
        System.out.printf("Total Receipts : $%.2f%n", totalReceipts);
 
        totalTrucks = 0;
        totalReceipts = 0.0;
        trucks.clear();
 
        System.out.println("\nTotals have been reset.");
        System.out.println("=========================================");
    }
}
