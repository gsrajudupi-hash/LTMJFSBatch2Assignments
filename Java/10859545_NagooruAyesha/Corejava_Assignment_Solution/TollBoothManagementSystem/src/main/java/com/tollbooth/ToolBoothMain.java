package com.tollbooth;

/**
 * Author  : 10859545
 * Date    : 23-11-2026
 * Time    : 09:56
 * Project : Corejava Assignment
 */

public class ToolBoothMain {
    public static void main(String[] args) {

        try {

            // Polymorphism:
            // Interface reference points to implementation object.
            TollBooth tollBooth = new TollBoothImpl();

            Truck truck1 =
                    new Truck("TRK001", "Ford", 5, 12500);

            Truck truck2 =
                    new Truck("TRK002", "Tata", 4, 10000);

            // Process first truck
            tollBooth.calculateToll(truck1);

            // Process second truck
            tollBooth.calculateToll(truck2);

            // Display accumulated totals
            tollBooth.displayTotals();

            // Collect money and reset counters
            tollBooth.collectReceipts();

            // Verify that totals were reset
            tollBooth.displayTotals();

        } catch (InvalidTruckDataException e) {

            System.out.println(
                    "Invalid truck data: " + e.getMessage()
            );

        } catch (Exception e) {

            System.out.println(
                    "Unexpected error: " + e.getMessage()
            );
        }
    }
}
