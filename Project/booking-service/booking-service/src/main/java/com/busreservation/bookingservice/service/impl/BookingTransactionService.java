package com.busreservation.bookingservice.service.impl;

import com.busreservation.bookingservice.dto.request.PassengerRequest;
import com.busreservation.bookingservice.dto.response.BookingResponse;
import com.busreservation.bookingservice.dto.response.SegmentFareResponse;
import com.busreservation.bookingservice.enums.*;
import com.busreservation.bookingservice.exception.*;
import com.busreservation.bookingservice.mapper.BookingMapper;
import com.busreservation.bookingservice.model.*;
import com.busreservation.bookingservice.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.math.*;
import java.time.Instant;
import java.util.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookingTransactionService {
    private final BookingRepository bookingRepository;
    private final SeatHoldRepository seatHoldRepository;
    private final BookingMapper bookingMapper;

    @Transactional
    public BookingResponse confirm(UUID holdGroupId, List<PassengerRequest> requests,
                                   SegmentFareResponse fare, String pnr) {
        log.info("BookingTransactionService :: confirm :: Init");
        List<SeatHold> holds = seatHoldRepository.findAndLockByHoldGroupId(holdGroupId);
        if (holds.isEmpty()) throw new ResourceNotFoundException("Seat hold group not found: " + holdGroupId);

        Optional<Booking> alreadyCreated = bookingRepository.findByHoldGroupId(holdGroupId);
        if (alreadyCreated.isPresent()) return bookingMapper.toResponse(alreadyCreated.get());

        validateHolds(holds, requests.size(), fare);
        BigDecimal perSeatFare = fare.segmentFare().setScale(2, RoundingMode.HALF_UP);
        BigDecimal total = perSeatFare.multiply(BigDecimal.valueOf(holds.size())).setScale(2, RoundingMode.HALF_UP);

        Booking booking = new Booking();
        booking.setPnr(pnr);
        booking.setHoldGroupId(holdGroupId);
        booking.setTripId(holds.get(0).getTripId());
        booking.setBoardingTripStopId(holds.get(0).getBoardingTripStopId());
        booking.setDroppingTripStopId(holds.get(0).getDroppingTripStopId());
        booking.setBookingStatus(BookingStatus.CONFIRMED);
        booking.setTotalFare(total);

        for (int i = 0; i < holds.size(); i++) {
            SeatHold hold = holds.get(i);
            Passenger passenger = bookingMapper.toPassengerEntity(requests.get(i));
            booking.addPassenger(passenger);

            BookingSeat seat = new BookingSeat();
            seat.setPassenger(passenger);
            seat.setSeatId(hold.getSeatId());
            seat.setSeatNumber(hold.getSeatNumber());
            seat.setFare(perSeatFare);
            seat.setAllocationStatus(SeatAllocationStatus.ALLOCATED);
            booking.addBookingSeat(seat);
            hold.setStatus(SeatHoldStatus.CONFIRMED);
        }

        seatHoldRepository.saveAll(holds);
        Booking saved = bookingRepository.saveAndFlush(booking);
        log.info("BookingTransactionService :: confirm :: Ends");
        return bookingMapper.toResponse(saved);
    }

    @Transactional
    public BookingResponse cancel(UUID bookingId) {
        log.info("BookingTransactionService :: cancel :: Init");
        Booking booking = bookingRepository.findByIdForUpdate(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with ID: " + bookingId));

        if (booking.getBookingStatus() == BookingStatus.CANCELLED) return bookingMapper.toResponse(booking);
        if (booking.getBookingStatus() != BookingStatus.CONFIRMED) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Only confirmed bookings can be cancelled");
        }
        if (booking.getHoldGroupId() == null) {
            throw new BusinessException("Booking has no linked hold group; seats cannot be safely released");
        }

        List<SeatHold> holds = seatHoldRepository.findAndLockByHoldGroupId(booking.getHoldGroupId());
        if (holds.isEmpty()) throw new BusinessException("Booking seat-hold records are missing");

        for (SeatHold hold : holds) {
            if (hold.getStatus() != SeatHoldStatus.CONFIRMED) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Seat-hold state is inconsistent; cancellation aborted");
            }
            hold.setStatus(SeatHoldStatus.RELEASED);
        }

        booking.getBookingSeats().forEach(s -> s.setAllocationStatus(SeatAllocationStatus.CANCELLED));
        booking.setBookingStatus(BookingStatus.CANCELLED);
        seatHoldRepository.saveAll(holds);
        Booking saved = bookingRepository.saveAndFlush(booking);
        log.info("BookingTransactionService :: cancel :: Ends");
        return bookingMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public BookingResponse getByHoldGroupId(UUID holdGroupId) {
        Booking booking = bookingRepository.findByHoldGroupId(holdGroupId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found for hold group: " + holdGroupId));
        return bookingMapper.toResponse(booking);
    }

    private void validateHolds(List<SeatHold> holds, int passengerCount, SegmentFareResponse fare) {
        Instant now = Instant.now();
        SeatHold first = holds.get(0);
        if (passengerCount != holds.size()) {
            throw new BusinessException("Passenger count must exactly match the number of held seats");
        }
        if (holds.stream().map(SeatHold::getSeatId).distinct().count() != holds.size()) {
            throw new BusinessException("Hold group contains duplicate seat IDs");
        }
        for (SeatHold hold : holds) {
            if (hold.getStatus() != SeatHoldStatus.ACTIVE || hold.getExpiresAt() == null
                    || !hold.getExpiresAt().isAfter(now)) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Seat hold is inactive or expired");
            }
            if (!first.getTripId().equals(hold.getTripId())
                    || !first.getBoardingTripStopId().equals(hold.getBoardingTripStopId())
                    || !first.getDroppingTripStopId().equals(hold.getDroppingTripStopId())) {
                throw new BusinessException("Hold group has inconsistent journey data");
            }
        }
        if (!first.getTripId().equals(fare.tripId())
                || !first.getBoardingTripStopId().equals(fare.boardingTripStopId())
                || !first.getDroppingTripStopId().equals(fare.droppingTripStopId())) {
            throw new BusinessException("Fare response does not match the selected journey");
        }
    }
}
