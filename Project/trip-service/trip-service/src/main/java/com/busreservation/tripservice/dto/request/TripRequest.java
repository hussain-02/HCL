package com.busreservation.tripservice.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TripRequest {

    @NotNull(message = "Route ID is required")
    private UUID routeId;

    @NotNull(message = "Bus ID is required")
    private UUID busId;

    @NotNull(message = "Departure time is required")
    private Instant departureTime;

    @NotNull(message = "Arrival time is required")
    private Instant arrivalTime;

    @NotNull(message = "Base fare is required")
    @DecimalMin(
            value = "0.01",
            message = "Base fare must be greater than zero"
    )
    @Digits(integer = 8, fraction = 2)
    private BigDecimal baseFare;

    @Pattern(
            regexp = "ACTIVE|CANCELLED|COMPLETED",
            message = "Invalid trip status"
    )
    private String tripStatus;
}