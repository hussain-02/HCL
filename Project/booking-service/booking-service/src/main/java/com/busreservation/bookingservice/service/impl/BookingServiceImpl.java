package com.busreservation.bookingservice.service.impl;

import com.busreservation.bookingservice.dao.BookingDAO;
import com.busreservation.bookingservice.dto.request.BookingCreateRequest;
import com.busreservation.bookingservice.dto.response.BookingResponse;
import com.busreservation.bookingservice.enums.BookingStatus;
import com.busreservation.bookingservice.exception.BusinessException;
import com.busreservation.bookingservice.exception.ResourceNotFoundException;
import com.busreservation.bookingservice.mapper.BookingMapper;
import com.busreservation.bookingservice.model.Booking;
import com.busreservation.bookingservice.service.BookingService;
import com.busreservation.bookingservice.service.TripValidationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookingServiceImpl implements BookingService {

    private static final String PNR_CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    private static final int PNR_LENGTH = 8;

    private static final int MAX_PASSENGERS = 6;

    private static final SecureRandom RANDOM = new SecureRandom();

    private final BookingDAO bookingDAO;
    private final BookingMapper bookingMapper;
    private final TripValidationService tripValidationService;

    @Override
    @Transactional
    public BookingResponse createBooking(BookingCreateRequest request) {
        log.info("BookingServiceImpl :: createBooking :: Init");
        validateJourney(request);

        if (request.getPassengers().size() > MAX_PASSENGERS) {
            throw new BusinessException("A booking cannot contain more than 6 passengers");
        }

        // Validate trip and journey through Trip Service
        tripValidationService.validateTripAndJourney(
                request.getTripId(),
                request.getBoardingTripStopId(),
                request.getDroppingTripStopId()
        );

        // Convert request into Booking and Passenger entities
        Booking booking = bookingMapper.toEntity(request);

        // Generate unique PNR
        booking.setPnr(generateUniquePnr());

        booking.setBookingStatus(BookingStatus.INITIATED);

        // Save booking only after successful trip validation
        Booking savedBooking = bookingDAO.save(booking);

        BookingResponse response = bookingMapper.toResponse(savedBooking);

        log.info("BookingServiceImpl :: createBooking :: Ends");
        return response;
    }

    @Override
    public BookingResponse getBookingById(UUID bookingId) {
        log.info("BookingServiceImpl :: getBookingById :: Init");
        Booking booking = bookingDAO.findById(bookingId).orElseThrow(() -> new ResourceNotFoundException("Booking not found with ID: " + bookingId));
        BookingResponse response = bookingMapper.toResponse(booking);
        log.info("BookingServiceImpl :: getBookingById :: Ends");
        return response;
    }

    @Override
    public BookingResponse getBookingByPnr(String pnr) {
        log.info("BookingServiceImpl :: getBookingByPnr :: Init");
        Booking booking = bookingDAO.findByPnr(pnr.trim().toUpperCase()).orElseThrow(() -> new ResourceNotFoundException("Booking not found with PNR: " + pnr));
        BookingResponse response = bookingMapper.toResponse(booking);
        log.info("BookingServiceImpl :: getBookingByPnr :: Ends");
        return response;
    }

    private void validateJourney(BookingCreateRequest request) {
        if (request.getBoardingTripStopId().equals(request.getDroppingTripStopId())) {
            throw new BusinessException("Boarding and dropping stops cannot be the same");
        }
    }

    private String generateUniquePnr() {
        String pnr;
        do {
            StringBuilder builder = new StringBuilder(PNR_LENGTH);
            for (int i = 0; i < PNR_LENGTH; i++) {
                int index = RANDOM.nextInt(PNR_CHARACTERS.length());
                builder.append(PNR_CHARACTERS.charAt(index));
            }
            pnr = builder.toString();
        } while (bookingDAO.existsByPnr(pnr));
        return pnr;
    }
}

