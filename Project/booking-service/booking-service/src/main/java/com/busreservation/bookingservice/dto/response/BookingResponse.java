package com.busreservation.bookingservice.dto.response;

import com.busreservation.bookingservice.enums.BookingStatus;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Getter
@Builder
public class BookingResponse {

    private UUID bookingId;
    private String pnr;
    private UUID tripId;
    private UUID boardingTripStopId;
    private UUID droppingTripStopId;
    private BookingStatus bookingStatus;
    private BigDecimal totalFare;
    private Instant createdAt;
    private List<PassengerResponse> passengers;
}