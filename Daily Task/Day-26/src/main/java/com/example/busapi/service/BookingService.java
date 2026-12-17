package com.example.busapi.service;

import com.example.busapi.dto.request.BookingRequest;
import com.example.busapi.dto.response.BookingResponse;
import com.example.busapi.exception.BookingNotFoundException;
import com.example.busapi.model.Booking;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookingService {

    private final Map<Long, Booking> bookings =
            new ConcurrentHashMap<>();

    private final AtomicLong idGenerator = new AtomicLong(100);

    public List<BookingResponse> getAllBookings() {

        return bookings.values()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public BookingResponse getBookingById(Long id) {

        Booking booking = bookings.get(id);

        if (booking == null) {
            throw new BookingNotFoundException(id);
        }

        return toResponse(booking);
    }

    public List<BookingResponse> searchBySource(String source) {

        return bookings.values()
                .stream()
                .filter(booking ->
                        booking.getSource().equalsIgnoreCase(source))
                .map(this::toResponse)
                .toList();
    }

    public BookingResponse createBooking(BookingRequest request) {

        Long id = idGenerator.incrementAndGet();

        Booking booking = new Booking(
                id,
                request.getPassengerName(),
                request.getSource(),
                request.getDestination()
        );

        bookings.put(id, booking);

        return toResponse(booking);
    }

    public BookingResponse updateBooking(
            Long id, BookingRequest request) {

        Booking booking = bookings.get(id);

        if (booking == null) {
            throw new BookingNotFoundException(id);
        }

        booking.setPassengerName(request.getPassengerName());
        booking.setSource(request.getSource());
        booking.setDestination(request.getDestination());

        return toResponse(booking);
    }

    public void deleteBooking(Long id) {

        Booking removed = bookings.remove(id);

        if (removed == null) {
            throw new BookingNotFoundException(id);
        }
    }

    private BookingResponse toResponse(Booking booking) {

        return new BookingResponse(
                booking.getId(),
                booking.getPassengerName(),
                booking.getSource(),
                booking.getDestination()
        );
    }
}