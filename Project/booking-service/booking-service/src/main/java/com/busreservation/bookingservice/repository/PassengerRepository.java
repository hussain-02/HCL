package com.busreservation.bookingservice.repository;

import com.busreservation.bookingservice.model.Passenger;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface PassengerRepository extends JpaRepository<Passenger, UUID> {

    List<Passenger> findByBooking_BookingId(UUID bookingId);
}