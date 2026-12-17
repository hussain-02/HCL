package com.busreservation.tripservice.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RouteRequest {

    @NotBlank(message = "Route name is required")
    @Size(max = 150, message = "Route name cannot exceed 150 characters")
    private String routeName;

    @NotNull(message = "Source stop ID is required")
    private UUID sourceStopId;

    @NotNull(message = "Destination stop ID is required")
    private UUID destinationStopId;

    @NotNull(message = "Distance is required")
    @DecimalMin(value = "0.1", message = "Distance must be greater than zero")
    private BigDecimal distanceKm;

    @NotBlank(message = "Route status is required")
    private String routeStatus;
}
