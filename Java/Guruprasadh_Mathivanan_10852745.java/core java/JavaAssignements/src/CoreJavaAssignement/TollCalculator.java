package CoreJavaAssignement;

import java.util.List;

/**
Author : 10852745
date :29 Nov 2026
time : 4:56:43 pm
project: JavaAssignements

A java program for 

*/


public interface TollCalculator {
	
	
	
	Vehicle findVehicle(List<Vehicle> vehicles, int vehicleId);

    Toll findToll(List<Toll> tolls, int tollId);
	
    double calculateWeightedUnits(Vehicle vehicle);

    double calculateTollByVehicle(Vehicle vehicle);

     double calculateTotalTollAmount(
            Toll toll);

   Integer getTruckCount(Toll toll,List<Vehicle> vehicles);
    
    

    
    
    
    
}


