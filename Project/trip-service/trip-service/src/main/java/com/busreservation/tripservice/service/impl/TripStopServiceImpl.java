package com.busreservation.tripservice.service.impl;

import com.busreservation.tripservice.dao.RouteStopDao;
import com.busreservation.tripservice.model.RouteStop;
import com.busreservation.tripservice.model.Trip;
import com.busreservation.tripservice.repository.TripRepository;
import com.busreservation.tripservice.dao.TripStopDao;
import com.busreservation.tripservice.dto.request.GenerateTripStopsRequest;
import com.busreservation.tripservice.dto.request.TripStopScheduleItem;
import com.busreservation.tripservice.dto.request.UpdateTripStopScheduleRequest;
import com.busreservation.tripservice.dto.response.TripStopResponse;
import com.busreservation.tripservice.mapper.TripStopMapper;
import com.busreservation.tripservice.model.TripStop;
import com.busreservation.tripservice.service.TripStopService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class TripStopServiceImpl implements TripStopService {

    private final TripStopDao tripStopDao;
    private final TripRepository tripRepository;
    private final RouteStopDao routeStopDao;
    private final TripStopMapper tripStopMapper;


    // 1. Generate TripStops
    @Override
    public List<TripStopResponse> generateTripStops(UUID tripId, GenerateTripStopsRequest request) {
        log.info("TripStopServiceImpl :: generateTripStops :: Init");
        Trip trip = tripRepository.findById(tripId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Trip not found: " + tripId));

        // Prevent duplicate generation.
        if (tripStopDao.existsByTripId(tripId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Trip stops have already been generated for this trip");
        }

        // Retrieve RouteStops in their correct sequence.
        // This DAO method must return records ordered by stopOrder.
        List<RouteStop> routeStops = routeStopDao.findAllByRouteId(trip.getRoute().getRouteId());

        if (routeStops == null || routeStops.size() < 2) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Route must contain at least two stops");
        }

        List<TripStopScheduleItem> scheduleItems = request.stops();

        // Request must contain exactly the route's stops.
        if (scheduleItems.size() != routeStops.size()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Submitted stop count must match route stop count");
        }

        List<TripStop> tripStops = new ArrayList<>();

        Instant previousDeparture = null;

        for (int i = 0; i < routeStops.size(); i++) {
            RouteStop routeStop = routeStops.get(i);
            TripStopScheduleItem schedule = scheduleItems.get(i);
            UUID expectedStopId = routeStop.getStop().getStopId();

            // Validate the sequence.
            if (!expectedStopId.equals(schedule.stopId())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid stop sequence at position " + (i + 1));
            }

            Instant arrival = schedule.arrivalTime();
            Instant departure = schedule.departureTime();

            boolean firstStop = (i == 0);
            boolean lastStop = (i == routeStops.size() - 1);

            // First stop: departure required, arrival must be null.
            if (firstStop) {
                if (arrival != null || departure == null) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "First stop must have departure time only");
                }

                if (!departure.equals(trip.getDepartureTime())) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "First stop departure must match trip departure time");
                }
            }

            // Last stop: arrival required, departure must be null.
            else if (lastStop) {

                if (arrival == null || departure != null) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Last stop must have arrival time only");
                }

                if (!arrival.equals(trip.getArrivalTime())) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Last stop arrival must match trip arrival time");
                }
            }

            // Intermediate stops require both times.
            else {

                if (arrival == null || departure == null) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Intermediate stops require arrival and departure times");
                }
            }

            // Validate arrival must not be after departure.
            if (arrival != null && departure != null && arrival.isAfter(departure)) {

                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Arrival time cannot be after departure time");
            }
            // Validate chronological order.

            if (arrival != null && previousDeparture != null && arrival.isBefore(previousDeparture)) {

                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Trip stop timings must be in chronological order");
            }

            TripStop tripStop = TripStop.builder().trip(trip).stop(routeStop.getStop()).stopOrder(i + 1).arrivalTime(arrival).departureTime(departure).build();

            tripStops.add(tripStop);

            if (departure != null) {
                previousDeparture = departure;
            } else if (arrival != null) {
                previousDeparture = arrival;
            }
        }

        List<TripStop> savedTripStops = tripStopDao.saveAll(tripStops);
        List<TripStopResponse> response = savedTripStops.stream().map(tripStopMapper::toResponse).toList();
        log.info("TripStopServiceImpl :: generateTripStops :: Ends");
        return response;
    }


    // 2. Get all TripStops for a trip

    @Override
    public List<TripStopResponse> getTripStops(UUID tripId) {
        log.info("TripStopServiceImpl :: getTripStops :: Init");
        if (!tripRepository.existsById(tripId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Trip not found: " + tripId);
        }
        List<TripStopResponse> response = tripStopDao.findByTripId(tripId).stream().map(tripStopMapper::toResponse).toList();
        log.info("TripStopServiceImpl :: getTripStops :: Ends");
        return response;
    }

    // 3. Get TripStop by ID
    @Override
    public TripStopResponse getTripStopById(UUID tripStopId) {
        log.info("TripStopServiceImpl :: getTripStopById :: Init");
        TripStop tripStop = tripStopDao.findById(tripStopId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Trip stop not found: " + tripStopId));
        TripStopResponse response = tripStopMapper.toResponse(tripStop);
        log.info("TripStopServiceImpl :: getTripStopById :: Ends");
        return response;
    }


    // 4. Update TripStop schedule
    @Override
    public TripStopResponse updateSchedule(UUID tripStopId, UpdateTripStopScheduleRequest request) {
        log.info("TripStopServiceImpl :: updateSchedule :: Init");
        TripStop tripStop = tripStopDao.findById(tripStopId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Trip stop not found: " + tripStopId));
        List<TripStop> allStops = tripStopDao.findByTripId(tripStop.getTrip().getTripId());
        int index = tripStop.getStopOrder() - 1;
        if (index < 0 || index >= allStops.size() || !allStops.get(index).getTripStopId().equals(tripStopId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Trip stop sequence is inconsistent");
        }

        tripStop.setArrivalTime(request.getArrivalTime());
        tripStop.setDepartureTime(request.getDepartureTime());
        allStops.set(index, tripStop);
        validateUpdatedSchedule(allStops, tripStop.getTrip());
        TripStopResponse response = tripStopMapper.toResponse(tripStop);
        log.info("TripStopServiceImpl :: updateSchedule :: Ends");
        return response;
    }


    // Shared validation for updated schedules
    private void validateUpdatedSchedule(List<TripStop> stops, Trip trip) {
        Instant previousDeparture = null;
        for (int i = 0; i < stops.size(); i++) {
            TripStop current = stops.get(i);
            Instant arrival = current.getArrivalTime();
            Instant departure = current.getDepartureTime();
            boolean first = i == 0;
            boolean last = i == stops.size() - 1;

            if (first) {
                if (arrival != null || departure == null || !departure.equals(trip.getDepartureTime())) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid first stop schedule");
                }
            } else if (last) {
                if (arrival == null || departure != null || !arrival.equals(trip.getArrivalTime())) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid final stop schedule");
                }
            } else {
                if (arrival == null || departure == null) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Intermediate stops require both arrival and departure times");
                }
            }
            if (arrival != null && departure != null && arrival.isAfter(departure)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Arrival cannot be after departure");
            }
            if (arrival != null && previousDeparture != null && arrival.isBefore(previousDeparture)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Stop schedule must be chronological");
            }
            if (departure != null) {
                previousDeparture = departure;
            } else if (arrival != null) {
                previousDeparture = arrival;
            }
        }
    }
}
