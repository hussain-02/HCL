package com.busreservation.tripservice.service;

import com.busreservation.tripservice.dto.request.GenerateTripStopsRequest;
import com.busreservation.tripservice.dto.request.UpdateTripStopScheduleRequest;
import com.busreservation.tripservice.dto.response.TripStopResponse;

import java.util.List;
import java.util.UUID;

public interface TripStopService {

    List<TripStopResponse> generateTripStops(UUID tripId, GenerateTripStopsRequest request);

    List<TripStopResponse> getTripStops(UUID tripId);

    TripStopResponse getTripStopById(UUID tripStopId);

    TripStopResponse updateSchedule(UUID tripStopId, UpdateTripStopScheduleRequest request);
}
