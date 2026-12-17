package com.busreservation.tripservice.dto.response;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RouteStopResponse {

    private UUID routeStopId;

    private UUID routeId;
    private String routeName;

    private UUID stopId;
    private String stopName;
    private String city;
    private String state;

    private Integer stopOrder;
}