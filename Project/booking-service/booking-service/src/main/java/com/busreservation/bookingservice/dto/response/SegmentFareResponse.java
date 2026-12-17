package com.busreservation.bookingservice.dto.response;

import java.math.BigDecimal;
import java.util.UUID;

public record SegmentFareResponse(
        UUID tripId,
        UUID boardingTripStopId,
        UUID droppingTripStopId,
        BigDecimal boardingDistance,
        BigDecimal droppingDistance,
        BigDecimal segmentDistance,
        BigDecimal totalRouteDistance,
        BigDecimal baseFare,
        BigDecimal segmentFare
) {
}