package com.busreservation.bookingservice.dto.response;

import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
public class TripResponse {

    private UUID tripId;

    private UUID routeId;

    private String routeName;

    private UUID busId;

    private String busNumber;

    private Instant departureTime;

    private Instant arrivalTime;

    private BigDecimal baseFare;

    private String tripStatus;

    private Instant createdAt;
}
