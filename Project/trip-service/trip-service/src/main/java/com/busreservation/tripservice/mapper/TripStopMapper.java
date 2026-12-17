package com.busreservation.tripservice.mapper;

import com.busreservation.tripservice.dto.response.TripStopResponse;
import com.busreservation.tripservice.model.TripStop;
import org.springframework.stereotype.Component;

@Component
public class TripStopMapper {

    public TripStopResponse toResponse(TripStop tripStop) {

        return TripStopResponse.builder()
                .tripStopId(tripStop.getTripStopId())
                .tripId(tripStop.getTrip().getTripId())
                .stopId(tripStop.getStop().getStopId())
                .stopOrder(tripStop.getStopOrder())
                .arrivalTime(tripStop.getArrivalTime())
                .departureTime(tripStop.getDepartureTime())
                .createdAt(tripStop.getCreatedAt())
                .build();
    }
}
