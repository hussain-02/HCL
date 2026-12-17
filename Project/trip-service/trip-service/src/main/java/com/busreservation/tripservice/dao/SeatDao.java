
package com.busreservation.tripservice.dao;

import com.busreservation.tripservice.model.Seat;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SeatDao {

    Seat save(Seat seat);

    List<Seat> findAllByBusId(UUID busId);

    Optional<Seat> findById(UUID seatId);

    boolean existsByBusIdAndSeatNumber(UUID busId, String seatNumber);

    boolean existsByBusIdAndSeatNumberAndSeatIdNot(UUID busId, String seatNumber, UUID seatId);

    void delete(Seat seat);
}
