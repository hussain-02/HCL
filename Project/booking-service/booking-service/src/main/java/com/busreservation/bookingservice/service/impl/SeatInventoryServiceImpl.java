package com.busreservation.bookingservice.service.impl;

import com.busreservation.bookingservice.client.dto.BusSeatResponse;
import com.busreservation.bookingservice.config.TripServiceClient;
import com.busreservation.bookingservice.dto.response.AvailableSeatResponse;
import com.busreservation.bookingservice.dto.response.TripResponse;
import com.busreservation.bookingservice.dto.response.TripStopResponse;
import com.busreservation.bookingservice.model.TripSeatInventory;
import com.busreservation.bookingservice.repository.SeatHoldRepository;
import com.busreservation.bookingservice.repository.TripSeatInventoryRepository;
import com.busreservation.bookingservice.service.SeatInventoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class SeatInventoryServiceImpl implements SeatInventoryService {

    private final TripServiceClient tripServiceClient;
    private final TripSeatInventoryRepository inventoryRepository;
    private final SeatHoldRepository seatHoldRepository;

    @Override
    @Transactional
    public void initializeInventory(UUID tripId) {

        log.info("SeatInventoryServiceImpl :: initializeInventory :: Init");

        TripResponse trip = tripServiceClient.getTripById(tripId);

        if (!"ACTIVE".equalsIgnoreCase(trip.getTripStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Seats cannot be initialized for an inactive trip");
        }

        List<BusSeatResponse> busSeats = tripServiceClient.getSeatsByBusId(trip.getBusId());

        if (busSeats == null || busSeats.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No physical seats found for this bus");
        }

        for (BusSeatResponse seat : busSeats) {

            inventoryRepository.insertIfAbsent(UUID.randomUUID(), tripId, trip.getBusId(), seat.seatId(), seat.seatNumber(), seat.seatType(), seat.seatPosition(), seat.berthLevel(), seat.deckNumber(), seat.rowNumber(), seat.columnNumber());
        }

        log.info("SeatInventoryServiceImpl :: initializeInventory :: Ends");
    }

    @Override
    @Transactional
    public List<AvailableSeatResponse> getAvailableSeats(UUID tripId, UUID boardingTripStopId, UUID droppingTripStopId) {

        log.info("SeatInventoryServiceImpl :: getAvailableSeats :: Init");

        StopRange range = validateJourney(tripId, boardingTripStopId, droppingTripStopId);

        initializeInventory(tripId);

        List<TripSeatInventory> inventory = inventoryRepository.findAllByTripIdOrderBySeatNumber(tripId);

        Instant now = Instant.now();

        List<AvailableSeatResponse> result = inventory.stream().map(seat -> {

            boolean occupied = seatHoldRepository.countConflictingHolds(
                    tripId,
                    seat.getSeatId(),
                    range.boardingOrder(),
                    range.droppingOrder(),
                    now
            ) > 0;
            return new AvailableSeatResponse(seat.getSeatId(), seat.getSeatNumber(), seat.getSeatType(), seat.getSeatPosition(), seat.getBerthLevel(), seat.getDeckNumber(), seat.getRowNumber(), seat.getColumnNumber(), !occupied);
        }).toList();

        log.info("SeatInventoryServiceImpl :: getAvailableSeats :: Ends");

        return result;
    }

    private StopRange validateJourney(UUID tripId, UUID boardingTripStopId, UUID droppingTripStopId) {

        if (boardingTripStopId.equals(droppingTripStopId)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Boarding and dropping stops cannot be the same");
        }

        List<TripStopResponse> stops = tripServiceClient.getTripStopsByTripId(tripId);

        TripStopResponse boarding = stops.stream().filter(stop -> boardingTripStopId.equals(stop.getTripStopId())).findFirst().orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid boarding stop for this trip"));

        TripStopResponse dropping = stops.stream().filter(stop -> droppingTripStopId.equals(stop.getTripStopId())).findFirst().orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid dropping stop for this trip"));

        if (!tripId.equals(boarding.getTripId()) || !tripId.equals(dropping.getTripId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Stops do not belong to the requested trip");
        }

        if (boarding.getStopOrder() >= dropping.getStopOrder()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Boarding stop must occur before dropping stop");
        }

        return new StopRange(boarding.getStopOrder(), dropping.getStopOrder());
    }

    private record StopRange(Integer boardingOrder, Integer droppingOrder) {
    }
}