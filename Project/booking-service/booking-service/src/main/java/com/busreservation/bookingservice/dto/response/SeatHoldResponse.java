package com.busreservation.bookingservice.dto.response;

import com.busreservation.bookingservice.enums.SeatHoldStatus;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record SeatHoldResponse(
        UUID holdGroupId,
        UUID tripId,
        UUID boardingTripStopId,
        UUID droppingTripStopId,
        List<HeldSeat> seats,
        Instant expiresAt,
        SeatHoldStatus status
) {
    public record HeldSeat(
            UUID holdId,
            UUID seatId,
            String seatNumber,
            SeatHoldStatus status
    ) {
    }
}