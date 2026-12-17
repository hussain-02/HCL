package com.busreservation.tripservice.service.impl;

import com.busreservation.tripservice.dto.response.TripSearchResponse;
import com.busreservation.tripservice.model.Trip;
import com.busreservation.tripservice.model.TripStop;
import com.busreservation.tripservice.repository.TripStopRepository;
import com.busreservation.tripservice.service.TripSearchService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class TripSearchServiceImpl implements TripSearchService {

    private final TripStopRepository tripStopRepository;

    private static final ZoneId INDIA_ZONE = ZoneId.of("Asia/Kolkata");

    @Override
    @Transactional(readOnly = true)
    public List<TripSearchResponse> searchTrips(UUID sourceStopId, UUID destinationStopId, LocalDate journeyDate) {

        log.info("TripSearchServiceImpl :: searchTrips :: Init");

        // 1. Validate source and destination
        if (sourceStopId == null || destinationStopId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Source and destination stop IDs are required");
        }

        if (sourceStopId.equals(destinationStopId)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Source and destination cannot be the same");
        }

        // 2. Validate journey date
        if (journeyDate == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Journey date is required");
        }

        LocalDate today = LocalDate.now(INDIA_ZONE);

        if (journeyDate.isBefore(today)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Journey date cannot be in the past");
        }

        // 3. Convert Indian local date into UTC Instants
        Instant startTime = journeyDate.atStartOfDay(INDIA_ZONE).toInstant();

        Instant endTime = journeyDate.plusDays(1).atStartOfDay(INDIA_ZONE).toInstant();

        // Exclude departures that have already passed today.
        if (journeyDate.equals(today)) {
            Instant now = Instant.now();

            if (now.isAfter(startTime)) {
                startTime = now;
            }
        }

        // 4. Find candidate trips using source stop and date
        List<TripStop> sourceStops = tripStopRepository.findByStop_StopIdAndDepartureTimeGreaterThanEqualAndDepartureTimeLessThan(sourceStopId, startTime, endTime);

        if (sourceStops.isEmpty()) {
            log.info("TripSearchServiceImpl :: searchTrips :: Ends");
            return List.of();
        }

        // 5. Extract unique trip IDs
        Set<UUID> tripIds = new HashSet<>();

        for (TripStop sourceStop : sourceStops) {
            tripIds.add(sourceStop.getTrip().getTripId());
        }

        // 6. Find destination stops within the same candidate trips
        List<TripStop> destinationStops = tripStopRepository.findByTrip_TripIdInAndStop_StopId(tripIds, destinationStopId);

        // 7. Index destination stops using trip ID
        Map<UUID, TripStop> destinationMap = new HashMap<>();

        for (TripStop destinationStop : destinationStops) {
            destinationMap.put(destinationStop.getTrip().getTripId(), destinationStop);
        }

        // 8. Match source and destination for each trip
        List<TripSearchResponse> results = new ArrayList<>();

        for (TripStop sourceStop : sourceStops) {

            Trip trip = sourceStop.getTrip();

            // Only active trips are searchable
            if (!"ACTIVE".equalsIgnoreCase(trip.getTripStatus())) {
                continue;
            }

            UUID tripId = trip.getTripId();

            TripStop destinationStop = destinationMap.get(tripId);

            // Destination must exist in the same trip
            if (destinationStop == null) {
                continue;
            }

            // 9. Source must come before destination
            if (sourceStop.getStopOrder() == null || destinationStop.getStopOrder() == null || sourceStop.getStopOrder() >= destinationStop.getStopOrder()) {
                continue;
            }

            // 10. Validate boarding and dropping times
            if (sourceStop.getDepartureTime() == null || destinationStop.getArrivalTime() == null) {
                continue;
            }

            if (destinationStop.getArrivalTime().isBefore(sourceStop.getDepartureTime())) {
                continue;
            }

            // 11. Build passenger search response
            TripSearchResponse response = TripSearchResponse.builder().tripId(tripId).routeId(trip.getRoute().getRouteId()).busId(trip.getBus().getBusId()).sourceStopId(sourceStopId).destinationStopId(destinationStopId).sourceStopOrder(sourceStop.getStopOrder()).destinationStopOrder(destinationStop.getStopOrder()).boardingTime(sourceStop.getDepartureTime()).droppingTime(destinationStop.getArrivalTime()).tripDepartureTime(trip.getDepartureTime()).tripArrivalTime(trip.getArrivalTime()).baseFare(trip.getBaseFare()).tripStatus(trip.getTripStatus()).build();

            results.add(response);
        }

        // 12. Sort by boarding time
        results.sort(Comparator.comparing(TripSearchResponse::getBoardingTime));

        log.info("TripSearchServiceImpl :: searchTrips :: Ends");

        return results;
    }
}
