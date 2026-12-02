package com.example.service;

import com.example.exception.InvalidTruckException;
import com.example.model.Truck;

import java.util.ArrayList;
import java.util.List;

public class TollBooth implements TollCalculator{

    private int totalTrucks;
    private double totalReceipts;
    private final List<Truck> truckList = new ArrayList<>();

    @Override
    public double calculateTollTruck(Truck truck) throws InvalidTruckException {
        if(truck == null){
            throw new InvalidTruckException("Truck cannot be null");
        }
        if(truck.getNumberOfAxles() <= 0){
            throw new InvalidTruckException("Invalid number of axles");
        }
        if(truck.getTotalWeight() <= 0){
            throw new InvalidTruckException("Invalid truck weight");
        }
        double axleCharge = truck.getNumberOfAxles() * 5;
        double weightUnits = truck.getTotalWeight() / 500;
        double weightCharge = weightUnits * 10;

        return axleCharge + weightCharge;
    }

    public void processTruck(Truck truck) throws InvalidTruckException{
        double toll = calculateTollTruck(truck);
        truckList.add(truck);
        totalTrucks++;
        totalReceipts += toll;
        System.out.println("TRUCK ARRIVAL");
        System.out.println("Truck Make   : " + truck.getTruckMake());
        System.out.println("Number of Axles   : " + truck.getNumberOfAxles());
        System.out.println("Total Weight   : " + truck.getTotalWeight());
        System.out.printf("Toll Due   : $%.2f%n", toll);
        System.out.println("==============================================");
    }

    public void displayTotals(){
        System.out.println("TOTAL SINCE LAST COLLECTION");
        System.out.println("Total Trucks   : " + totalTrucks);
        System.out.printf("Total Receipts   : $%.2f%n", totalReceipts );
        System.out.println("==============================================");
    }

    public void collectReceipts(){
        System.out.println("COLLECTING RECEIPTS");
        System.out.println("Total Trucks   : " + totalTrucks);
        System.out.printf("Total Receipts   : $%.2f%n", totalReceipts );
        System.out.println("==============================================");

        totalTrucks = 0;
        totalReceipts = 0.0;
        truckList.clear();
    }
}
