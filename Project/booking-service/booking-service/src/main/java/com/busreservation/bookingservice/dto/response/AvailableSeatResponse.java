package com.busreservation.bookingservice.dto.response;

import java.util.UUID;

public record AvailableSeatResponse(
        UUID seatId,
        String seatNumber,
        String seatType,
        String seatPosition,
        String berthLevel,
        Integer deckNumber,
        Integer rowNumber,
        Integer columnNumber,
        boolean available
) {
}