package com.tollbooth;


public class Truck {

   private String truckId;
   private String truckMake;
   private int numberOfAxles;
   private double totalWeight;

   // Constructor
   public Truck(String truckId, String truckMake,
                int numberOfAxles, double totalWeight) {

       this.truckId = truckId;
       this.truckMake = truckMake;
       this.numberOfAxles = numberOfAxles;
       this.totalWeight = totalWeight;
   }

   // Getters
   public String getTruckId() {
       return truckId;
   }

   public String getTruckMake() {
       return truckMake;
   }

   public int getNumberOfAxles() {
       return numberOfAxles;
   }

   public double getTotalWeight() {
       return totalWeight;
   }
}
