package com.busreservation.tripservice.mapper;

import com.busreservation.tripservice.dto.response.TripResponse;
import com.busreservation.tripservice.model.Trip;

import org.springframework.stereotype.Component;

@Component
public class TripMapper {

    /**
     * Converts a Trip entity into a response DTO.
     */
    public TripResponse toResponse(Trip trip) {

        return TripResponse.builder().tripId(trip.getTripId())

                .routeId(trip.getRoute().getRouteId()).routeName(trip.getRoute().getRouteName())

                .busId(trip.getBus().getBusId()).busNumber(trip.getBus().getBusNumber())

                .departureTime(trip.getDepartureTime()).arrivalTime(trip.getArrivalTime())

                .baseFare(trip.getBaseFare()).tripStatus(trip.getTripStatus()).createdAt(trip.getCreatedAt())

                .build();
    }
}