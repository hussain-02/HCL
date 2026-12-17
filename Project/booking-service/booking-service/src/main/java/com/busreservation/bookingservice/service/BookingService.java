package com.busreservation.bookingservice.service;

import com.busreservation.bookingservice.dto.request.BookingCreateRequest;
import com.busreservation.bookingservice.dto.response.BookingResponse;

import java.util.UUID;

public interface BookingService {

    BookingResponse createBooking(BookingCreateRequest request);

    BookingResponse getBookingById(UUID bookingId);

    BookingResponse getBookingByPnr(String pnr);
}

