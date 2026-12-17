package com.busreservation.bookingservice.controller;

import com.busreservation.bookingservice.constants.EndpointConstants;
import com.busreservation.bookingservice.dto.request.BookingCreateRequest;
import com.busreservation.bookingservice.dto.response.ApiResponse;
import com.busreservation.bookingservice.dto.response.BookingResponse;
import com.busreservation.bookingservice.service.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointConstants.BASE_URL)
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<ApiResponse<BookingResponse>> createBooking(@Valid @RequestBody BookingCreateRequest request) {
        log.info("BookingController :: createBooking :: Init");
        BookingResponse bookingResponse = bookingService.createBooking(request);
        ApiResponse<BookingResponse> response = ApiResponse.success("Booking initiated successfully", bookingResponse);
        log.info("BookingController :: createBooking :: Ends");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping(EndpointConstants.BOOKING_ID)
    public ResponseEntity<ApiResponse<BookingResponse>> getBookingById(@PathVariable UUID bookingId) {
        log.info("BookingController :: getBookingById :: Init");
        BookingResponse bookingResponse = bookingService.getBookingById(bookingId);
        ApiResponse<BookingResponse> response = ApiResponse.success("Booking retrieved successfully", bookingResponse);
        log.info("BookingController :: getBookingById :: Ends");
        return ResponseEntity.ok(response);
    }

    @GetMapping(EndpointConstants.PNR)
    public ResponseEntity<ApiResponse<BookingResponse>> getBookingByPnr(@PathVariable String pnr) {
        log.info("BookingController :: getBookingByPnr :: Init");
        BookingResponse bookingResponse = bookingService.getBookingByPnr(pnr);
        ApiResponse<BookingResponse> response = ApiResponse.success("Booking retrieved successfully", bookingResponse);
        log.info("BookingController :: getBookingByPnr :: Ends");
        return ResponseEntity.ok(response);
    }
}
