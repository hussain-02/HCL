package com.busreservation.tripservice.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RouteResponse {

    private UUID routeId;
    private String routeName;

    private UUID sourceStopId;
    private String sourceStopName;

    private UUID destinationStopId;
    private String destinationStopName;

    private BigDecimal distanceKm;
    private String routeStatus;
}
