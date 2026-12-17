package com.busreservation.tripservice.dao.impl;

import com.busreservation.tripservice.dao.TripDao;
import com.busreservation.tripservice.model.Trip;
import com.busreservation.tripservice.repository.TripRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
@Slf4j
public class TripDaoImpl implements TripDao {

    private final TripRepository tripRepository;

    /**
     * Saves a Trip entity into the database.
     */
    @Override
    public Trip save(Trip trip) {

        log.info("TripDaoImpl :: save :: Init");

        Trip savedTrip = tripRepository.save(trip);

        log.info("TripDaoImpl :: save :: Ends");

        return savedTrip;
    }

    /**
     * Finds a Trip using its primary key.
     */
    @Override
    public Optional<Trip> findById(UUID tripId) {

        log.info("TripDaoImpl :: findById :: Init");

        Optional<Trip> trip = tripRepository.findById(tripId);

        log.info("TripDaoImpl :: findById :: Ends");

        return trip;
    }

    /**
     * Retrieves all Trip records.
     */
    @Override
    public List<Trip> findAll() {

        log.info("TripDaoImpl :: findAll :: Init");

        List<Trip> trips = tripRepository.findAll();

        log.info("TripDaoImpl :: findAll :: Ends");

        return trips;
    }

    /**
     * Retrieves Trips for a particular Route.
     */
    @Override
    public List<Trip> findByRouteId(UUID routeId) {

        log.info("TripDaoImpl :: findByRouteId :: Init");

        List<Trip> trips = tripRepository.findByRoute_RouteIdOrderByDepartureTimeAsc(routeId);

        log.info("TripDaoImpl :: findByRouteId :: Ends");

        return trips;
    }

    /**
     * Checks whether a Bus is already scheduled during the requested period.
     */
    @Override
    public boolean existsOverlappingTrip(UUID busId, Instant departureTime, Instant arrivalTime) {

        log.info("TripDaoImpl :: existsOverlappingTrip :: Init");

        boolean exists = tripRepository.existsByBus_BusIdAndTripStatusAndDepartureTimeLessThanAndArrivalTimeGreaterThan(busId, "ACTIVE", arrivalTime, departureTime);

        log.info("TripDaoImpl :: existsOverlappingTrip :: Ends");

        return exists;
    }

    /**
     * Checks schedule conflicts while excluding the current Trip.
     */
    @Override
    public boolean existsOverlappingTripExcludingId(UUID busId, Instant departureTime, Instant arrivalTime, UUID tripId) {

        log.info("TripDaoImpl :: existsOverlappingTripExcludingId :: Init");

        boolean exists = tripRepository.existsByBus_BusIdAndTripStatusAndDepartureTimeLessThanAndArrivalTimeGreaterThanAndTripIdNot(busId, "ACTIVE", arrivalTime, departureTime, tripId);

        log.info("TripDaoImpl :: existsOverlappingTripExcludingId :: Ends");

        return exists;
    }
}