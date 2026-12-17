package com.busreservation.tripservice.service;

import com.busreservation.tripservice.dto.response.TripSearchResponse;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface TripSearchService {

    List<TripSearchResponse> searchTrips(UUID sourceStopId, UUID destinationStopId, LocalDate journeyDate);
}
