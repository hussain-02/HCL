package com.busreservation.tripservice.controller;

import com.busreservation.tripservice.constants.EndpointConstants;
import com.busreservation.tripservice.dto.request.TripRequest;
import com.busreservation.tripservice.dto.response.TripResponse;
import com.busreservation.tripservice.service.TripService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointConstants.BASE_URL + EndpointConstants.TRIPS)
public class TripController {

    private final TripService tripService;

    /**
     * Creates a new scheduled Trip.
     */
    @PostMapping
    public ResponseEntity<TripResponse> createTrip(@Valid @RequestBody TripRequest request) {
        log.info("TripController :: createTrip :: Init");
        TripResponse response = tripService.createTrip(request);
        log.info("TripController :: createTrip :: Ends");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Retrieves all scheduled Trips.
     */
//    @GetMapping(EndpointConstants.GET_ALL_TRIP)
//    public ResponseEntity<List<TripResponse>> getAllTrips() {
//        log.info("TripController :: getAllTrips :: Init");
//        List<TripResponse> response = tripService.getAllTrips();
//        log.info("TripController :: getAllTrips :: Ends");
//        return ResponseEntity.ok(response);
//    }

    /**
     * Retrieves a Trip using its UUID.
     */
    @GetMapping(EndpointConstants.GET_TRIP_BY_ID)
    public ResponseEntity<TripResponse> getTripById(@PathVariable UUID tripId) {
        log.info("TripController :: getTripById :: Init");
        TripResponse response = tripService.getTripById(tripId);
        log.info("TripController :: getTripById :: Ends");
        return ResponseEntity.ok(response);
    }

    /**
     * Retrieves all Trips for a particular Route.
     */
    @GetMapping(EndpointConstants.GET_TRIP_BY_ROUTE)
    public ResponseEntity<List<TripResponse>> getTripsByRoute(@PathVariable UUID routeId) {
        log.info("TripController :: getTripsByRoute :: Init");
        List<TripResponse> response = tripService.getTripsByRoute(routeId);
        log.info("TripController :: getTripsByRoute :: Ends");
        return ResponseEntity.ok(response);
    }

    /**
     * Updates the details of an existing Trip.
     */
    @PutMapping(EndpointConstants.UPDATE_TRIP)
    public ResponseEntity<TripResponse> updateTrip(@PathVariable UUID tripId, @Valid @RequestBody TripRequest request) {
        log.info("TripController :: updateTrip :: Init");
        TripResponse response = tripService.updateTrip(tripId, request);
        log.info("TripController :: updateTrip :: Ends");
        return ResponseEntity.ok(response);
    }

    /**
     * Cancels an existing Trip without deleting its history.
     */
    @PatchMapping(EndpointConstants.CANCEL_TRIP)
    public ResponseEntity<TripResponse> cancelTrip(@PathVariable UUID tripId) {
        log.info("TripController :: cancelTrip :: Init");
        TripResponse response = tripService.cancelTrip(tripId);
        log.info("TripController :: cancelTrip :: Ends");
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<Page<TripResponse>> getAllTrips(
            @PageableDefault(size = 10) Pageable pageable) {

        return ResponseEntity.ok(
                tripService.getAllTrips(pageable)
        );
    }
}