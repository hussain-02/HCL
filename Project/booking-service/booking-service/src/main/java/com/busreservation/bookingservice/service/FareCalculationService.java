package com.busreservation.bookingservice.service;

import com.busreservation.bookingservice.dto.response.SegmentFareResponse;

import java.util.UUID;

public interface FareCalculationService {

    SegmentFareResponse calculateFare(UUID tripId, UUID boardingTripStopId, UUID droppingTripStopId);
}
