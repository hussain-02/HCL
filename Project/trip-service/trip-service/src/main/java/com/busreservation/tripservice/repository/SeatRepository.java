
package com.busreservation.tripservice.repository;

import com.busreservation.tripservice.model.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SeatRepository extends JpaRepository<Seat, UUID> {

    List<Seat> findAllByBus_BusId(UUID busId);

    boolean existsByBus_BusIdAndSeatNumber(UUID busId, String seatNumber);

    boolean existsByBus_BusIdAndSeatNumberAndSeatIdNot(UUID busId, String seatNumber, UUID seatId);
}
