package com.tollbooth;

import java.util.ArrayList;
import java.util.List;

public class TollBoothImpl implements TollBooth {

    private static final double AXLE_RATE = 5.0;
    private static final double WEIGHT_UNIT_RATE = 10.0;
    private static final double WEIGHT_UNIT = 500.0;

    private int totalTrucks;
    private double totalReceipts;

    private final List<Truck> processedTrucks = new ArrayList<>();

    @Override
    public void calculateToll(Truck truck) {

        double axleCharge =
                truck.getNumberOfAxles() * AXLE_RATE;

        double weightUnits =
                truck.getTotalWeight() / WEIGHT_UNIT;

        double weightCharge =
                weightUnits * WEIGHT_UNIT_RATE;

        double toll = axleCharge + weightCharge;

        totalTrucks++;
        totalReceipts += toll;

        processedTrucks.add(truck);

        System.out.println();
        System.out.println("========================================");
        System.out.println("             TRUCK ARRIVAL");
        System.out.println("========================================");
        System.out.println("Truck ID       : " + truck.getTruckId());
        System.out.println("Truck Make     : " + truck.getMake());
        System.out.println("Number of Axles: " + truck.getNumberOfAxles());
        System.out.printf(
                "Total Weight   : %.0f kg%n",
                truck.getTotalWeight()
        );
        System.out.printf("Toll Due       : $%.2f%n", toll);
        System.out.println("========================================");
    }

    @Override
    public void displayTotals() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("     TOTALS SINCE LAST COLLECTION");
        System.out.println("========================================");
        System.out.println("Total Trucks   : " + totalTrucks);
        System.out.printf(
                "Total Receipts : $%.2f%n",
                totalReceipts
        );
        System.out.println("========================================");
    }

    @Override
    public void collectReceipts() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("          COLLECTING RECEIPTS");
        System.out.println("========================================");
        System.out.println("Total Trucks   : " + totalTrucks);
        System.out.printf(
                "Total Receipts : $%.2f%n",
                totalReceipts
        );
        System.out.println("========================================");

        totalTrucks = 0;
        totalReceipts = 0.0;
        processedTrucks.clear();

        System.out.println();
        System.out.println("Totals have been reset.");
    }
}