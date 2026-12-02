package com.example;

    import com.example.exception.InvalidTruckException;
    import com.example.model.Truck;
    import com.example.service.TollBooth;


public class Main {
    public static void main(String[] args) {
        TollBooth tollBooth = new TollBooth();
        try{
            Truck truck1 = new Truck("T101", "Ford", 5, 12500);
            Truck truck2 = new Truck("T102", "Volvo", 4, 10000);
            tollBooth.processTruck(truck1);
            tollBooth.processTruck(truck2);
            tollBooth.displayTotals();
            tollBooth.collectReceipts();
        } catch (InvalidTruckException e){
            System.out.println("Error: " + e.getMessage());
        }
    }
}