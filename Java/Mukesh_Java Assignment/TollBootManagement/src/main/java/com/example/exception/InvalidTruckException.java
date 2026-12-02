package com.example.exception;

public class InvalidTruckException extends RuntimeException{

    public InvalidTruckException(String message){
        super(message);
    }
}
