package com.busreservation.tripservice.service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.busreservation.tripservice.dto.request.TripRequest;
import com.busreservation.tripservice.dto.response.TripResponse;

import java.util.List;
import java.util.UUID;

public interface TripService {

    Page<TripResponse> getAllTrips(Pageable pageable);

    TripResponse createTrip(TripRequest request);

    List<TripResponse> getAllTrips();

    TripResponse getTripById(UUID tripId);

    List<TripResponse> getTripsByRoute(UUID routeId);

    TripResponse updateTrip(UUID tripId, TripRequest request);

    TripResponse cancelTrip(UUID tripId);
}