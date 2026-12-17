package com.busreservation.tripservice.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RouteStopRequest {

    @NotNull(message = "Stop ID is required")
    private UUID stopId;

    @NotNull(message = "Stop order is required")
    @Positive(message = "Stop order must be greater than zero")
    private Integer stopOrder;
}