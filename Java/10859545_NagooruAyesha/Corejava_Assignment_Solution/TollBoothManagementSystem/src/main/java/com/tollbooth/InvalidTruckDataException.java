package com.tollbooth;

public class InvalidTruckDataException extends Exception {

    public InvalidTruckDataException(String message) {
        super(message);
    }
}