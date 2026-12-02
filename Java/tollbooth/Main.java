package com.tollbooth;

public class Main {

   public static void main(String[] args) {

       // Create TollBooth object
       TollBooth booth = new TollBooth();

       // Create truck objects
       Truck truck1 = new Truck(
               "T101", "Ford", 5, 12500);

       Truck truck2 = new Truck(
               "T102", "Volvo", 4, 10000);
       
       Truck truck3 = new Truck(
               "T103", "Tata", 6, 15000);
       
       // Process trucks
       booth.processTruck(truck1);
       booth.processTruck(truck2);
       booth.processTruck(truck3);

       // Display totals
       booth.displayTotals();

       // Collect receipts
       booth.collectReceipts();

       // Display totals after collection
       booth.displayTotals();
   }
}
