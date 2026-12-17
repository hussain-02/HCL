package com.busreservation.bookingservice.constants;

public final class MessageConstants {

    private MessageConstants() {
    }

    public static final String SERVICE_RUNNING =
            "Booking Service is running successfully";

    public static final String RESOURCE_NOT_FOUND =
            "Requested resource was not found";

    public static final String INTERNAL_SERVER_ERROR =
            "An unexpected internal server error occurred";

    public static final String VALIDATION_FAILED =
            "Request validation failed";

}
