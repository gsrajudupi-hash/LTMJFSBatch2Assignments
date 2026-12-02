package com.sudipta.tollbooth.exception;

public class InvalidTruckDataException extends IllegalArgumentException {
    public InvalidTruckDataException(String message) {
        super(message);
    }
}
