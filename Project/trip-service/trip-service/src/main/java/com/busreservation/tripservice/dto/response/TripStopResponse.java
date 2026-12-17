package com.busreservation.tripservice.dto.response;

import lombok.Builder;
import lombok.Getter;
import java.time.Instant;
import java.util.UUID;

@Getter
@Builder
public class TripStopResponse {

    private UUID tripStopId;

    private UUID tripId;

    private UUID stopId;

    private Integer stopOrder;

    private Instant arrivalTime;

    private Instant departureTime;

    private Instant createdAt;
}
