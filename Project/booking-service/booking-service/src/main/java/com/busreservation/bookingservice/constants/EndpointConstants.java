package com.busreservation.bookingservice.constants;

public final class EndpointConstants {

    private EndpointConstants() {
    }

    public static final String BASE_URL = "/api/v1/booking";

    public static final String HEALTH = "/health";


    public static final String BOOKING_ID = "/{bookingId}";
    public static final String PNR = "/pnr/{pnr}";

}


