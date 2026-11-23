package com.courier.models;

public class InvalidWeightException extends Exception {

    //Custom Exception Class
    public InvalidWeightException(String message) {
        super(message);
    }
}
