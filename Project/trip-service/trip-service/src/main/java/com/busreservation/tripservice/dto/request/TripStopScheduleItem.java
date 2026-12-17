package com.busreservation.tripservice.dto.request;

import jakarta.validation.constraints.NotNull;
import java.time.Instant;
import java.util.UUID;

public record TripStopScheduleItem(

        @NotNull(message = "Stop ID is required")
        UUID stopId,

        Instant arrivalTime,

        Instant departureTime

) {}

