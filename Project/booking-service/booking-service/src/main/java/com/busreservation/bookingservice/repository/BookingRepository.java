package com.busreservation.bookingservice.repository;

import com.busreservation.bookingservice.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.lang.ScopedValue;
import java.util.Optional;
import java.util.UUID;

public interface BookingRepository extends JpaRepository<Booking, UUID> {

    Optional<Booking> findByPnr(String pnr);

    boolean existsByPnr(String pnr);

    Optional<Booking> findByHoldGroupId(UUID holdGroupId);

    Optional<Booking> findByIdForUpdate(UUID bookingId);
}