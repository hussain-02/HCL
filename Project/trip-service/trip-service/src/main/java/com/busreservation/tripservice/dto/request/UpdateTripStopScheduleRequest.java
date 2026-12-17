package com.busreservation.tripservice.dto.request;

import java.time.Instant;
import lombok.*;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateTripStopScheduleRequest {

    private Instant arrivalTime;

    private Instant departureTime;
}