
package com.busreservation.tripservice.dao.impl;

import com.busreservation.tripservice.dao.SeatDao;
import com.busreservation.tripservice.model.Seat;
import com.busreservation.tripservice.repository.SeatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class SeatDaoImpl implements SeatDao {

    private final SeatRepository seatRepository;

    @Override
    public Seat save(Seat seat) {
        return seatRepository.save(seat);
    }

    @Override
    public List<Seat> findAllByBusId(UUID busId) {
        return seatRepository.findAllByBus_BusId(busId);
    }

    @Override
    public Optional<Seat> findById(UUID seatId) {
        return seatRepository.findById(seatId);
    }

    @Override
    public boolean existsByBusIdAndSeatNumber(UUID busId, String seatNumber) {
        return seatRepository.existsByBus_BusIdAndSeatNumber(busId, seatNumber);
    }

    @Override
    public boolean existsByBusIdAndSeatNumberAndSeatIdNot(UUID busId, String seatNumber, UUID seatId) {

        return seatRepository.existsByBus_BusIdAndSeatNumberAndSeatIdNot(busId, seatNumber, seatId);
    }

    @Override
    public void delete(Seat seat) {
        seatRepository.delete(seat);
    }
}
