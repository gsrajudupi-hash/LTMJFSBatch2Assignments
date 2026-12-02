package com.sudipta.tollbooth.service;

import com.sudipta.tollbooth.exception.InvalidTruckDataException;
import com.sudipta.tollbooth.model.Truck;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HighwayTollBoothTest {
    @Test void calculatesAssignmentExample() {
        TollBooth booth = new HighwayTollBooth();
        assertEquals(275.0, booth.calculateToll(new Truck("1", "Ford", 5, 12_500)));
    }

    @Test void tracksAndResetsTotals() {
        TollBooth booth = new HighwayTollBooth();
        booth.processArrival(new Truck("1", "Ford", 5, 12_500));
        booth.processArrival(new Truck("2", "Volvo", 4, 11_500));
        assertEquals(2, booth.getTotalTrucks());
        assertEquals(525.0, booth.getTotalReceipts());
        booth.collectReceipts();
        assertEquals(0, booth.getTotalTrucks());
        assertEquals(0.0, booth.getTotalReceipts());
    }

    @Test void rejectsInvalidTruckData() {
        assertThrows(InvalidTruckDataException.class, () -> new Truck("", "Ford", 5, 12_500));
        assertThrows(InvalidTruckDataException.class, () -> new Truck("1", "Ford", 0, 12_500));
    }
}
