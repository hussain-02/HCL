package com.busreservation.bookingservice.dao.impl;


import com.busreservation.bookingservice.dao.BookingDAO;
import com.busreservation.bookingservice.model.Booking;
import com.busreservation.bookingservice.repository.BookingRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class BookingDAOImpl implements BookingDAO {

    private final BookingRepository bookingRepository;

    @Override
    public Booking save(Booking booking) {
        return bookingRepository.save(booking);
    }

    @Override
    public Optional<Booking> findById(UUID bookingId) {
        return bookingRepository.findById(bookingId);
    }

    @Override
    public Optional<Booking> findByPnr(String pnr) {
        return bookingRepository.findByPnr(pnr);
    }

    @Override
    public boolean existsByPnr(String pnr) {
        return bookingRepository.existsByPnr(pnr);
    }
}

