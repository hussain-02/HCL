package com.busreservation.bookingservice.service;

import java.util.UUID;

public interface TripValidationService {

    void validateTripAndJourney(UUID tripId, UUID boardingTripStopId, UUID droppingTripStopId);
}

