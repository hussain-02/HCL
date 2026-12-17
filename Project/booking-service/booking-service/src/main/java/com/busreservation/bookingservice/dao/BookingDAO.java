package com.busreservation.bookingservice.dao;

import com.busreservation.bookingservice.model.Booking;

import java.util.Optional;
import java.util.UUID;

public interface BookingDAO {

    Booking save(Booking booking);

    Optional<Booking> findById(UUID bookingId);

    Optional<Booking> findByPnr(String pnr);

    boolean existsByPnr(String pnr);
}