package com.busreservation.tripservice.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TripSearchResponse {

    private UUID tripId;

    private UUID routeId;

    private UUID busId;

    private UUID sourceStopId;

    private UUID destinationStopId;

    private Integer sourceStopOrder;

    private Integer destinationStopOrder;

    private Instant boardingTime;

    private Instant droppingTime;

    private Instant tripDepartureTime;

    private Instant tripArrivalTime;

    private BigDecimal baseFare;

    private String tripStatus;
}
