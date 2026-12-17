package com.busreservation.bookingservice.service.impl;

import com.busreservation.bookingservice.config.TripServiceClient;
import com.busreservation.bookingservice.dto.request.SeatHoldRequest;
import com.busreservation.bookingservice.dto.response.SeatHoldResponse;
import com.busreservation.bookingservice.enums.SeatHoldStatus;
import com.busreservation.bookingservice.model.SeatHold;
import com.busreservation.bookingservice.model.TripSeatInventory;
import com.busreservation.bookingservice.repository.SeatHoldRepository;
import com.busreservation.bookingservice.repository.TripSeatInventoryRepository;
import com.busreservation.bookingservice.service.SeatHoldService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class SeatHoldServiceImpl implements SeatHoldService {

    private static final long HOLD_DURATION_MINUTES = 5;

    private final TripServiceClient tripServiceClient;
    private final TripSeatInventoryRepository inventoryRepository;
    private final SeatHoldRepository seatHoldRepository;

    @Override
    @Transactional
    public SeatHoldResponse holdSeats(SeatHoldRequest request) {

        log.info("SeatHoldServiceImpl :: holdSeats :: Init");

        validateRequest(request);

        var trip = tripServiceClient.getTripById(request.tripId());

        if (!"ACTIVE".equalsIgnoreCase(trip.getTripStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Cannot hold seats for an inactive trip");
        }

        StopRange range = validateJourney(request.tripId(), request.boardingTripStopId(), request.droppingTripStopId());

        initializeInventory(request.tripId(), trip.getBusId());

        List<UUID> sortedSeatIds = request.seatIds().stream().sorted(Comparator.comparing(UUID::toString)).toList();

        // Lock inventory rows in deterministic order.
        List<TripSeatInventory> lockedSeats = inventoryRepository.findAndLockSeats(request.tripId(), sortedSeatIds);

        if (lockedSeats.size() != sortedSeatIds.size()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "One or more selected seats do not belong to this trip");
        }

        Instant now = Instant.now();

        // Check every requested seat before inserting any hold.
        for (UUID seatId : sortedSeatIds) {

            boolean alreadyOccupied = seatHoldRepository.countConflictingHolds(
                    request.tripId(),
                    seatId,
                    range.boardingOrder(),
                    range.droppingOrder(),
                    Instant.now()
            ) > 0;

            if (alreadyOccupied) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Seat " + seatId + " is already held or booked for an overlapping journey");
            }
        }

        UUID holdGroupId = UUID.randomUUID();
        Instant expiresAt = now.plusSeconds(HOLD_DURATION_MINUTES * 60);

        List<SeatHold> holds = new ArrayList<>();

        for (TripSeatInventory seat : lockedSeats) {

            SeatHold hold = new SeatHold();

            hold.setHoldGroupId(holdGroupId);
            hold.setTripId(request.tripId());
            hold.setSeatId(seat.getSeatId());
            hold.setSeatNumber(seat.getSeatNumber());

            hold.setBoardingTripStopId(request.boardingTripStopId());
            hold.setDroppingTripStopId(request.droppingTripStopId());

            hold.setBoardingStopOrder(range.boardingOrder());
            hold.setDroppingStopOrder(range.droppingOrder());

            hold.setStatus(SeatHoldStatus.ACTIVE);
            hold.setExpiresAt(expiresAt);

            holds.add(hold);
        }

        List<SeatHold> savedHolds = seatHoldRepository.saveAll(holds);

        log.info("SeatHoldServiceImpl :: holdSeats :: Ends");

        return buildResponse(savedHolds);
    }

    @Override
    @Transactional
    public SeatHoldResponse getHold(UUID holdGroupId) {

        log.info("SeatHoldServiceImpl :: getHold :: Init");

        List<SeatHold> holds = seatHoldRepository.findAndLockByHoldGroupId(holdGroupId);

        if (holds.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Seat hold not found");
        }

        expireIfNecessary(holds);

        log.info("SeatHoldServiceImpl :: getHold :: Ends");

        return buildResponse(holds);
    }

    @Override
    @Transactional
    public SeatHoldResponse releaseHold(UUID holdGroupId) {

        log.info("SeatHoldServiceImpl :: releaseHold :: Init");

        List<SeatHold> holds = seatHoldRepository.findAndLockByHoldGroupId(holdGroupId);

        if (holds.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Seat hold not found");
        }

        Instant now = Instant.now();

        for (SeatHold hold : holds) {

            if (hold.getStatus() == SeatHoldStatus.ACTIVE) {

                if (!hold.getExpiresAt().isAfter(now)) {
                    hold.setStatus(SeatHoldStatus.EXPIRED);
                } else {
                    hold.setStatus(SeatHoldStatus.RELEASED);
                }
            }
        }

        List<SeatHold> savedHolds = seatHoldRepository.saveAll(holds);

        log.info("SeatHoldServiceImpl :: releaseHold :: Ends");

        return buildResponse(savedHolds);
    }

    private void validateRequest(SeatHoldRequest request) {

        if (request.seatIds() == null || request.seatIds().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "At least one seat must be selected");
        }

        if (request.seatIds().size() > 6) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A maximum of six seats can be held in one request");
        }

        Set<UUID> uniqueSeatIds = new HashSet<>(request.seatIds());

        if (uniqueSeatIds.size() != request.seatIds().size()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Duplicate seat IDs are not allowed");
        }
    }

    private void initializeInventory(UUID tripId, UUID busId) {

        var seats = tripServiceClient.getSeatsByBusId(busId);

        if (seats == null || seats.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No physical seats found for this bus");
        }

        for (var seat : seats) {

            inventoryRepository.insertIfAbsent(UUID.randomUUID(), tripId, busId, seat.seatId(), seat.seatNumber(), seat.seatType(), seat.seatPosition(), seat.berthLevel(), seat.deckNumber(), seat.rowNumber(), seat.columnNumber());
        }
    }

    private StopRange validateJourney(UUID tripId, UUID boardingTripStopId, UUID droppingTripStopId) {

        if (boardingTripStopId.equals(droppingTripStopId)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Boarding and dropping stops cannot be the same");
        }

        var stops = tripServiceClient.getTripStopsByTripId(tripId);

        var boarding = stops.stream().filter(stop -> boardingTripStopId.equals(stop.getTripStopId())).findFirst().orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid boarding stop"));

        var dropping = stops.stream().filter(stop -> droppingTripStopId.equals(stop.getTripStopId())).findFirst().orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid dropping stop"));

        if (!tripId.equals(boarding.getTripId()) || !tripId.equals(dropping.getTripId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Stops do not belong to this trip");
        }

        if (boarding.getStopOrder() >= dropping.getStopOrder()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Boarding stop must occur before dropping stop");
        }

        return new StopRange(boarding.getStopOrder(), dropping.getStopOrder());
    }

    private void expireIfNecessary(List<SeatHold> holds) {

        Instant now = Instant.now();
        boolean changed = false;

        for (SeatHold hold : holds) {

            if (hold.getStatus() == SeatHoldStatus.ACTIVE && !hold.getExpiresAt().isAfter(now)) {

                hold.setStatus(SeatHoldStatus.EXPIRED);
                changed = true;
            }
        }

        if (changed) {
            seatHoldRepository.saveAll(holds);
        }
    }

    private SeatHoldResponse buildResponse(List<SeatHold> holds) {

        SeatHold first = holds.get(0);

        List<SeatHoldResponse.HeldSeat> seats = holds.stream().map(hold -> new SeatHoldResponse.HeldSeat(hold.getHoldId(), hold.getSeatId(), hold.getSeatNumber(), hold.getStatus())).toList();

        Instant expiresAt = holds.stream().map(SeatHold::getExpiresAt).min(Instant::compareTo).orElse(null);

        SeatHoldStatus groupStatus = holds.stream().map(SeatHold::getStatus).distinct().count() == 1 ? first.getStatus() : SeatHoldStatus.ACTIVE;

        return new SeatHoldResponse(first.getHoldGroupId(), first.getTripId(), first.getBoardingTripStopId(), first.getDroppingTripStopId(), seats, expiresAt, groupStatus);
    }

    // Runs every 30 seconds to mark expired active holds.
    @Transactional
    @Scheduled(fixedDelay = 30000)
    public void expireOldHolds() {
        log.info("SeatHoldServiceImpl :: expireOldHolds :: Init");

        int expiredCount = seatHoldRepository.expireOldHolds(Instant.now());

        log.info("Expired holds count: {}", expiredCount);

        log.info("SeatHoldServiceImpl :: expireOldHolds :: Ends");
    }

    private record StopRange(Integer boardingOrder, Integer droppingOrder) {
    }
}