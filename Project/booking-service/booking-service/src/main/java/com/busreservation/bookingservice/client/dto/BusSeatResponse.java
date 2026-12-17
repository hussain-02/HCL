package com.busreservation.bookingservice.client.dto;

import java.util.UUID;

public record BusSeatResponse(
        String berthLevel,
        UUID busId,
        String busNumber,
        Integer columnNumber,
        Integer deckNumber,
        Integer rowNumber,
        UUID seatId,
        String seatNumber,
        String seatPosition,
        String seatType
) {
}