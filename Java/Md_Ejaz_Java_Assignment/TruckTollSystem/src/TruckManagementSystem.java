import java.util.Scanner;

public class TruckManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Interface reference - Runtime polymorphism
        TollPriceCalculatorImpl calculator = new TollPriceCalculatorImpl();
        TollBooth tollBooth = new TollBooth(calculator);
        while (true) {
            System.out.println("\n===== TOLL BOOTH MANAGEMENT SYSTEM =====");
            System.out.println("1. Truck Arrival");
            System.out.println("2. Display Totals");
            System.out.println("3. Collect Receipts");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        System.out.print("Enter Truck ID: ");
                        String truckId = scanner.nextLine();
                        System.out.print("Enter Truck Make: ");
                        String make = scanner.nextLine();
                        System.out.print("Enter Number of Axles: ");
                        int axles = Integer.parseInt(scanner.nextLine());
                        System.out.print("Enter Total Weight (kg): ");
                        double weight = Double.parseDouble(scanner.nextLine());
                        Truck truck = new Truck(
                                truckId, make, axles, weight
                        );
                        tollBooth.processTruck(truck);
                        break;
                    case 2:
                        tollBooth.displayTotals();
                        break;
                    case 3:
                        tollBooth.collectReceipts();
                        break;
                    case 4:
                        System.out.println("Thank you for using Toll Booth System!");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid truck details: " + e.getMessage());
            }
        }
    }
}