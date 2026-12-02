package com.example.service;


import com.example.exception.InvalidTruckException;
import com.example.model.Truck;

public interface TollCalculator {

    double calculateTollTruck(Truck truck)
            throws InvalidTruckException;

}

