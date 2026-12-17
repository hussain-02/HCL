package com.busreservation.tripservice.service.impl;

import com.busreservation.tripservice.dao.RouteStopDao;
import com.busreservation.tripservice.dao.TripDao;

import com.busreservation.tripservice.dto.request.TripRequest;
import com.busreservation.tripservice.dto.response.TripResponse;

import com.busreservation.tripservice.mapper.TripMapper;

import com.busreservation.tripservice.model.Bus;
import com.busreservation.tripservice.model.Route;
import com.busreservation.tripservice.model.RouteStop;
import com.busreservation.tripservice.model.Trip;

import com.busreservation.tripservice.repository.BusRepository;
import com.busreservation.tripservice.repository.RouteRepository;

import com.busreservation.tripservice.repository.TripRepository;
import com.busreservation.tripservice.service.TripService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
@Service
@RequiredArgsConstructor
@Slf4j
public class TripServiceImpl implements TripService {

    private final TripDao tripDao;
    private final RouteStopDao routeStopDao;

    private final RouteRepository routeRepository;
    private final BusRepository busRepository;
    private final TripRepository tripRepository;

    private final TripMapper tripMapper;

    /**
     * Creates a scheduled journey after validating Route, Bus,
     * RouteStops, timings, fare and bus availability.
     */
    @Override
    public TripResponse createTrip(TripRequest request) {
        log.info("TripServiceImpl :: createTrip :: Init");
        Route route = getRoute(request.getRouteId());
        Bus bus = getBus(request.getBusId());
        validateTripDetails(request);
        validateRoute(route);
        validateRouteStops(route.getRouteId());

        String status = request.getTripStatus() == null ? "ACTIVE" : request.getTripStatus();

        validateBusSchedule(bus.getBusId(), request.getDepartureTime(), request.getArrivalTime(), null, status);

        Trip trip = new Trip();

        trip.setRoute(route);
        trip.setBus(bus);
        trip.setDepartureTime(request.getDepartureTime());
        trip.setArrivalTime(request.getArrivalTime());
        trip.setBaseFare(request.getBaseFare());
        trip.setTripStatus(status);

        Trip savedTrip = tripDao.save(trip);

        log.info("TripServiceImpl :: createTrip :: Ends");

        return tripMapper.toResponse(savedTrip);
    }

    /**
     * Retrieves every scheduled journey.
     */
    @Override
    @Transactional(readOnly = true)
    public List<TripResponse> getAllTrips() {

        log.info("TripServiceImpl :: getAllTrips :: Init");

        List<TripResponse> response = tripDao.findAll().stream().map(tripMapper::toResponse).toList();

        log.info("TripServiceImpl :: getAllTrips :: Ends");

        return response;
    }

    /**
     * Retrieves a single Trip using its UUID.
     */
    @Override
    public TripResponse getTripById(UUID tripId) {

        log.info("TripServiceImpl :: getTripById :: Init");

        Trip trip = getTrip(tripId);

        TripResponse response = tripMapper.toResponse(trip);

        log.info("TripServiceImpl :: getTripById :: Ends");

        return response;
    }

    /**
     * Retrieves all journeys operating on a particular Route.
     */
    @Override
    public List<TripResponse> getTripsByRoute(UUID routeId) {

        log.info("TripServiceImpl :: getTripsByRoute :: Init");

        getRoute(routeId);

        List<TripResponse> response = tripDao.findByRouteId(routeId).stream().map(tripMapper::toResponse).toList();

        log.info("TripServiceImpl :: getTripsByRoute :: Ends");

        return response;
    }

    /**
     * Updates the schedule, bus, route, fare and status of a Trip.
     */
    @Override
    public TripResponse updateTrip(UUID tripId, TripRequest request) {

        log.info("TripServiceImpl :: updateTrip :: Init");

        Trip trip = getTrip(tripId);

        Route route = getRoute(request.getRouteId());
        Bus bus = getBus(request.getBusId());

        validateTripDetails(request);
        validateRoute(route);
        validateRouteStops(route.getRouteId());

        String status = request.getTripStatus() == null ? trip.getTripStatus() : request.getTripStatus();

        validateBusSchedule(bus.getBusId(), request.getDepartureTime(), request.getArrivalTime(), tripId, status);

        trip.setRoute(route);
        trip.setBus(bus);
        trip.setDepartureTime(request.getDepartureTime());
        trip.setArrivalTime(request.getArrivalTime());
        trip.setBaseFare(request.getBaseFare());
        trip.setTripStatus(status);

        Trip updatedTrip = tripDao.save(trip);

        log.info("TripServiceImpl :: updateTrip :: Ends");

        return tripMapper.toResponse(updatedTrip);
    }

    /**
     * Cancels a Trip without physically deleting its history.
     */
    @Override
    public TripResponse cancelTrip(UUID tripId) {
        log.info("TripServiceImpl :: cancelTrip :: Init");
        Trip trip = getTrip(tripId);
        if ("COMPLETED".equals(trip.getTripStatus())) {
            throw new IllegalArgumentException("A completed trip cannot be cancelled");
        }
        trip.setTripStatus("CANCELLED");
        Trip cancelledTrip = tripDao.save(trip);
        log.info("TripServiceImpl :: cancelTrip :: Ends");
        return tripMapper.toResponse(cancelledTrip);
    }

    // Finds an existing Route.
    private Route getRoute(UUID routeId) {

        return routeRepository.findById(routeId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Route not found: " + routeId));
    }

    // Finds an existing Bus.
    private Bus getBus(UUID busId) {

        return busRepository.findById(busId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Bus not found: " + busId));
    }

    // Finds an existing Trip.
    private Trip getTrip(UUID tripId) {

        return tripDao.findById(tripId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Trip not found: " + tripId));
    }

    // Ensures the Route is available for scheduling.
    private void validateRoute(Route route) {

        if (!"ACTIVE".equalsIgnoreCase(route.getRouteStatus())) {
            throw new IllegalArgumentException("Cannot schedule a trip on an inactive route");
        }
    }

    // Ensures that the Route has a valid ordered stop list.
    private void validateRouteStops(UUID routeId) {

        log.info("TripServiceImpl :: validateRouteStops :: Init");

        Route route = getRoute(routeId);

        List<RouteStop> routeStops = routeStopDao.findAllByRouteId(routeId);

        if (routeStops.size() < 2) {
            throw new IllegalArgumentException("A route must contain at least two stops");
        }

        UUID firstStopId = routeStops.get(0).getStop().getStopId();

        UUID lastStopId = routeStops.get(routeStops.size() - 1).getStop().getStopId();

        if (!firstStopId.equals(route.getSourceStop().getStopId())) {
            throw new IllegalArgumentException("The first route stop must be the source stop");
        }

        if (!lastStopId.equals(route.getDestinationStop().getStopId())) {
            throw new IllegalArgumentException("The last route stop must be the destination stop");
        }

        log.info("TripServiceImpl :: validateRouteStops :: Ends");
    }

    // Validates the scheduled timings and fare.
    private void validateTripDetails(TripRequest request) {

        Instant departure = request.getDepartureTime();
        Instant arrival = request.getArrivalTime();

        if (!departure.isBefore(arrival)) {
            throw new IllegalArgumentException("Departure time must be before arrival time");
        }

        BigDecimal fare = request.getBaseFare();

        if (fare == null || fare.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Base fare must be greater than zero");
        }
    }


    // Rejects an overlapping active schedule for the same Bus.
    private void validateBusSchedule(UUID busId, Instant departure, Instant arrival, UUID excludingTripId, String status) {

        if (!"ACTIVE".equalsIgnoreCase(status)) {
            return;
        }

        boolean overlapping;

        if (excludingTripId == null) {

            overlapping = tripDao.existsOverlappingTrip(busId, departure, arrival);

        } else {

            overlapping = tripDao.existsOverlappingTripExcludingId(busId, departure, arrival, excludingTripId);
        }

        if (overlapping) {
            throw new IllegalArgumentException("This bus already has an overlapping active trip");
        }
    }

    @Override
    public Page<TripResponse> getAllTrips(Pageable pageable) {

        Page<Trip> trips = tripRepository.findAll(pageable);

        return trips.map(tripMapper::toResponse);
    }
}