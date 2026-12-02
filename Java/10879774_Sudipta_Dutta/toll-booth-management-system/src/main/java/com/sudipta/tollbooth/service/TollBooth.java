package com.sudipta.tollbooth.service;

import com.sudipta.tollbooth.model.Vehicle;

public interface TollBooth {
    double calculateToll(Vehicle vehicle);
    double processArrival(Vehicle vehicle);
    void displayTotals();
    void collectReceipts();
    int getTotalTrucks();
    double getTotalReceipts();
}
