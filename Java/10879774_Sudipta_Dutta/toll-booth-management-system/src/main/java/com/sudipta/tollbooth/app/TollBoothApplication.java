package com.sudipta.tollbooth.app;

import com.sudipta.tollbooth.exception.InvalidTruckDataException;
import com.sudipta.tollbooth.model.Truck;
import com.sudipta.tollbooth.model.Vehicle;
import com.sudipta.tollbooth.service.HighwayTollBooth;
import com.sudipta.tollbooth.service.TollBooth;
import java.util.Scanner;

public final class TollBoothApplication {
    private TollBoothApplication() { }

    public static void main(String[] args) {
        TollBooth booth = new HighwayTollBooth();
        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                String choice = scanner.nextLine().trim();
                try {
                    switch (choice) {
                        case "1" -> registerTruck(scanner, booth);
                        case "2" -> booth.displayTotals();
                        case "3" -> booth.collectReceipts();
                        case "4" -> runSampleScenario(booth);
                        case "0" -> running = false;
                        default -> System.out.println("Invalid option. Choose 0 to 4.");
                    }
                } catch (InvalidTruckDataException | NumberFormatException ex) {
                    System.out.println("Input error: " + ex.getMessage());
                }
            }
        }
        System.out.println("Toll Booth Management System closed.");
    }

    private static void printMenu() {
        System.out.println("\n1. Process truck arrival");
        System.out.println("2. Display totals");
        System.out.println("3. Collect receipts and reset");
        System.out.println("4. Run sample scenario");
        System.out.println("0. Exit");
        System.out.print("Select an option: ");
    }

    private static void registerTruck(Scanner scanner, TollBooth booth) {
        System.out.print("Truck identification: ");
        String id = scanner.nextLine();
        System.out.print("Truck make: ");
        String make = scanner.nextLine();
        System.out.print("Number of axles: ");
        int axles = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Total weight in kg: ");
        double weight = Double.parseDouble(scanner.nextLine().trim());
        Vehicle truck = new Truck(id, make, axles, weight);
        booth.processArrival(truck);
    }

    private static void runSampleScenario(TollBooth booth) {
        booth.processArrival(new Truck("TRK-001", "Ford", 5, 12_500));
        booth.processArrival(new Truck("TRK-002", "Volvo", 4, 11_500));
        booth.displayTotals();
    }
}
