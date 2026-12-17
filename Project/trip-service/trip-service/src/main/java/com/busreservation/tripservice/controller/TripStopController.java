package com.busreservation.tripservice.controller;

import com.busreservation.tripservice.constants.EndpointConstants;
import com.busreservation.tripservice.dto.request.GenerateTripStopsRequest;
import com.busreservation.tripservice.dto.request.UpdateTripStopScheduleRequest;
import com.busreservation.tripservice.dto.response.TripStopResponse;
import com.busreservation.tripservice.service.TripStopService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointConstants.BASE_URL + EndpointConstants.TRIP_STOPS)
public class TripStopController {

    private final TripStopService tripStopService;

    // Generate all stops for a trip
    @PostMapping(EndpointConstants.GENERATE_TRIP_STOP)
    public ResponseEntity<List<TripStopResponse>> generateTripStops(@PathVariable("tripId") UUID tripId, @Valid @RequestBody GenerateTripStopsRequest request) {
        log.info("TripStopController :: generateTripStops :: Init");
        List<TripStopResponse> response = tripStopService.generateTripStops(tripId, request);
        log.info("TripStopController :: generateTripStops :: Ends");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    // Get all stops for a trip
    @GetMapping(EndpointConstants.GET_TRIPS_STOPS)
    public ResponseEntity<List<TripStopResponse>> getTripStops(@PathVariable("tripId") UUID tripId) {
        log.info("TripStopController :: getTripStops :: Init");
        List<TripStopResponse> response = tripStopService.getTripStops(tripId);
        log.info("TripStopController :: getTripStops :: Ends");
        return ResponseEntity.ok(response);
    }

    // Get one TripStop
    @GetMapping(EndpointConstants.GET_TRIP_STOP_BY_ID)
    public ResponseEntity<TripStopResponse> getTripStopById(@PathVariable("tripStopId") UUID tripStopId) {
        log.info("TripStopController :: getTripStopById :: Init");
        TripStopResponse response = tripStopService.getTripStopById(tripStopId);
        log.info("TripStopController :: getTripStopById :: Ends");
        return ResponseEntity.ok(response);
    }

    // Update one TripStop schedule
    @PutMapping(EndpointConstants.UPDATE_SCHEDULE)
    public ResponseEntity<TripStopResponse> updateSchedule(@PathVariable("tripStopId") UUID tripStopId, @Valid @RequestBody UpdateTripStopScheduleRequest request) {
        log.info("TripStopController :: updateSchedule :: Init");
        TripStopResponse response = tripStopService.updateSchedule(tripStopId, request);
        log.info("TripStopController :: updateSchedule :: Ends");
        return ResponseEntity.ok(response);
    }
}
