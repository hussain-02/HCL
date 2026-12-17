package com.busreservation.bookingservice.dto.response;

import lombok.Getter;
import lombok.Setter;
import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
public class TripStopResponse {

    private UUID tripStopId;

    private UUID tripId;

    private UUID stopId;

    private Integer stopOrder;

    private Instant arrivalTime;

    private Instant departureTime;

    private Instant createdAt;
}

