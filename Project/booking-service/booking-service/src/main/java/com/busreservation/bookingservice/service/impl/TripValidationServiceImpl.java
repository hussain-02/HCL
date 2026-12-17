package com.busreservation.bookingservice.service.impl;

import com.busreservation.bookingservice.config.TripServiceClient;
import com.busreservation.bookingservice.dto.response.TripResponse;
import com.busreservation.bookingservice.dto.response.TripStopResponse;
import com.busreservation.bookingservice.exception.BusinessException;
import com.busreservation.bookingservice.exception.ResourceNotFoundException;
import com.busreservation.bookingservice.exception.TripServiceUnavailableException;
import com.busreservation.bookingservice.service.TripValidationService;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class TripValidationServiceImpl implements TripValidationService {

    private final TripServiceClient tripServiceClient;

    @Override
    public void validateTripAndJourney(UUID tripId, UUID boardingTripStopId, UUID droppingTripStopId) {
        log.info("TripValidationServiceImpl :: validateTripAndJourney :: Init");
        // Step 1: Retrieve trip details
        TripResponse trip = fetchTrip(tripId);

        // Step 2: Check trip status
        validateTripStatus(trip);

        // Step 3: Retrieve all stops belonging to this trip
        List<TripStopResponse> tripStops = fetchTripStops(tripId);

        // Step 4: Find boarding stop
        TripStopResponse boardingStop = findTripStop(tripStops, boardingTripStopId);

        // Step 5: Find dropping stop
        TripStopResponse droppingStop = findTripStop(tripStops, droppingTripStopId);

        // Step 6: Verify both stops belong to the requested trip
        validateStopTripOwnership(tripId, boardingStop, droppingStop);

        // Step 7: Validate journey direction
        validateStopOrder(boardingStop, droppingStop);

        log.info("TripValidationServiceImpl :: validateTripAndJourney :: Ends");
    }

    private TripResponse fetchTrip(UUID tripId) {
        try {
            return tripServiceClient.getTripById(tripId);

        } catch (FeignException exception) {
            if (exception.status() == 404) {
                throw new ResourceNotFoundException("Trip not found with ID: " + tripId);
            }
            throw new TripServiceUnavailableException("Unable to retrieve trip details from Trip Service", exception);
        }
    }

    private List<TripStopResponse> fetchTripStops(UUID tripId) {
        try {
            List<TripStopResponse> tripStops = tripServiceClient.getTripStopsByTripId(tripId);
            if (tripStops == null || tripStops.isEmpty()) {
                throw new BusinessException("No stops are configured for this trip");
            }
            return tripStops;
        } catch (FeignException exception) {
            if (exception.status() == 404) {
                throw new ResourceNotFoundException("Trip stops not found for trip ID: " + tripId);
            }
            throw new TripServiceUnavailableException("Unable to retrieve trip stops from Trip Service", exception);
        }
    }

    private void validateTripStatus(TripResponse trip) {

        if (trip.getTripStatus() == null || !"ACTIVE".equalsIgnoreCase(trip.getTripStatus())) {

            throw new BusinessException("Booking is not allowed for an inactive trip");
        }
    }

    private TripStopResponse findTripStop(List<TripStopResponse> tripStops, UUID tripStopId) {

        return tripStops.stream().filter(stop -> stop.getTripStopId().equals(tripStopId)).findFirst().orElseThrow(() -> new ResourceNotFoundException("Trip stop not found with ID: " + tripStopId));
    }

    private void validateStopTripOwnership(UUID requestedTripId, TripStopResponse boardingStop, TripStopResponse droppingStop) {

        boolean boardingBelongsToTrip = requestedTripId.equals(boardingStop.getTripId());

        boolean droppingBelongsToTrip = requestedTripId.equals(droppingStop.getTripId());

        if (!boardingBelongsToTrip || !droppingBelongsToTrip) {

            throw new BusinessException("Boarding and dropping stops must belong to the requested trip");
        }
    }

    private void validateStopOrder(TripStopResponse boardingStop, TripStopResponse droppingStop) {

        if (boardingStop.getStopOrder() == null || droppingStop.getStopOrder() == null) {

            throw new BusinessException("Trip stop order is not configured correctly");
        }

        if (boardingStop.getStopOrder() >= droppingStop.getStopOrder()) {

            throw new BusinessException("Invalid journey: boarding stop must occur before dropping stop");
        }
    }
}

