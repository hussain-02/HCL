package com.busreservation.tripservice.constants;

public final class EndpointConstants {

    public static final String BASE_URL = "/api/v1/trip";

    // Stop endpoints
    public static final String STOP_BY_ID = "/{stopId}";

    // Route endpoints
    public static final String ROUTES = "/routes";
    public static final String ROUTE_BY_ID = "/{routeId}";

    // Route stop endpoints
    public static final String CREATE_ROUTE_STOP = "/{routeId}/stops";
    public static final String GET_ROUTE_STOPS = "/{routeId}/stops";
    public static final String GET_ROUTE_STOP_BY_ID = "/route-stops/{routeStopId}";
    public static final String UPDATE_ROUTE_STOP = "/route-stops/{routeStopId}";
    public static final String DELETE_ROUTE_STOP = "/route-stops/{routeStopId}";
    // Bus endpoints
    public static final String BUSES =  "/buses";
    public static final String BUS_BY_ID = "/{busId}";

    // Seat endpoints
    public static final String SEATS =  "/seats";
    public static final String CREATE_SAET = "/{busId}/seats";
    public static final String SEAT_BY_ID = "/{seatId}";
    public static final String GET_SEAT_BY_BUS_ID = "/buses/{busId}/seats";
    public static final String UPDATE_SEAT_BY_ID = "/{seatId}" ;
    public static final String DELETE_SEAT_BY_ID = "/{seatId}" ;



    // Trip endpoints
    public static final String TRIPS = "/trips";
    public static final String GET_ALL_TRIP = "";
    public static final String GET_TRIP_BY_ID = "/{tripId}";
    public static final String GET_TRIP_BY_ROUTE = "/routes/{routeId}/trips";
    public static final String UPDATE_TRIP = "/{tripId}";
    public static final String CANCEL_TRIP = "/{tripId}/cancel";


    // Trip stop endpoints

    // Trip stop endpoints
    public static final String TRIP_STOPS = "/trip-stops";
    public static final String GENERATE_TRIP_STOP = "/{tripId}/stops/generate";
    public static final String GET_TRIPS_STOPS = "/{tripId}/stops";
    public static final String GET_TRIP_STOP_BY_ID = "/{tripStopId}";
    public static final String UPDATE_SCHEDULE = "/{tripStopId}/schedule";

}
