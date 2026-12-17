package com.busreservation.tripservice.dao;

import com.busreservation.tripservice.model.Trip;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TripDao {

    // Persists a new or updated Trip.
    Trip save(Trip trip);

    // Retrieves one Trip by its UUID.
    Optional<Trip> findById(UUID tripId);

    // Retrieves all scheduled Trips.
    List<Trip> findAll();

    // Retrieves Trips belonging to a Route.
    List<Trip> findByRouteId(UUID routeId);

    // Checks whether a Bus has an overlapping active Trip.
    boolean existsOverlappingTrip(UUID busId, Instant departureTime, Instant arrivalTime);

    // Checks overlapping Trips while excluding the current Trip.
    boolean existsOverlappingTripExcludingId(UUID busId, Instant departureTime, Instant arrivalTime, UUID tripId);
}