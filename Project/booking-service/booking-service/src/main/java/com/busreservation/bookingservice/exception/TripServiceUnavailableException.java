package com.busreservation.bookingservice.exception;

public class TripServiceUnavailableException extends RuntimeException {

    public TripServiceUnavailableException(String message) {
        super(message);
    }

    public TripServiceUnavailableException(String message, Throwable cause) {
        super(message, cause);
    }
}
