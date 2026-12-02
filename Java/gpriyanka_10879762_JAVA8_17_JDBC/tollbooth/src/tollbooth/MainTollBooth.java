package tollbooth;

import java.util.Scanner;

/**
 * Author :10879762 Date :20 Nov 2026 Time :12:34:41 pm Project
 * :TollBoothManagement
 */

public class MainTollBooth {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		TollBooth booth = new TollBoothImpl();
		boolean running = true;
		
		while (running) {
			
			System.out.println("\n===== TOLL BOOTH MANAGEMENT =====");
			System.out.println("1. Process Truck");
			System.out.println("2. Display Totals");
			System.out.println("3. Collect Receipts");
			System.out.println("4. Exit");
			System.out.print("Enter your choice: ");
			
			try {
				
				int choice = Integer.parseInt(scanner.nextLine());
				
				switch (choice) {
				
				case 1:
					System.out.print("Enter Truck ID: ");
					String id = scanner.nextLine();
					
					System.out.print("Enter Truck Make: ");
					String make = scanner.nextLine();
					
					System.out.print("Enter Number of Axles: ");
					int axles = Integer.parseInt(scanner.nextLine());
					
					System.out.print("Enter Total Weight (kg): ");
					double weight = Double.parseDouble(scanner.nextLine());
					
					Truck truck = new Truck(id, make, axles, weight);
					booth.processTruck(truck);
					break;
				
				case 2:
					booth.displayTotals();
					break;
				
				case 3:
					booth.collectReceipts();
					break;
				
				case 4:
					running = false;
					System.out.println("Thank you! Toll Booth System Closed.");
					break;
				
				default:
					System.out.println("Invalid choice. Please try again.");
				}
			} 
			catch (NumberFormatException e) {
				System.out.println("Invalid input. Please enter a valid number.");
			} 
			catch (InvalidTruckException e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
		scanner.close();
	}

}
