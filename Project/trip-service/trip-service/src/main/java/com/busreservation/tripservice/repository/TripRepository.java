package com.busreservation.tripservice.repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.busreservation.tripservice.model.Trip;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface TripRepository extends JpaRepository<Trip, UUID> {

    List<Trip> findByRoute_RouteIdOrderByDepartureTimeAsc(UUID routeId);

    Page<Trip> findAll(Pageable pageable);

    List<Trip> findByTripStatusOrderByDepartureTimeAsc(String tripStatus);

    boolean existsByBus_BusIdAndTripStatusAndDepartureTimeLessThanAndArrivalTimeGreaterThan(UUID busId, String tripStatus, Instant requestedArrival, Instant requestedDeparture);

    boolean existsByBus_BusIdAndTripStatusAndDepartureTimeLessThanAndArrivalTimeGreaterThanAndTripIdNot(UUID busId, String tripStatus, Instant requestedArrival, Instant requestedDeparture, UUID tripId);
}