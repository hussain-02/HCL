
package com.busreservation.tripservice.service.impl;

import com.busreservation.tripservice.dao.SeatDao;
import com.busreservation.tripservice.dto.request.SeatRequest;
import com.busreservation.tripservice.dto.response.SeatResponse;
import com.busreservation.tripservice.exception.SeatNotFoundException;
import com.busreservation.tripservice.mapper.SeatMapper;
import com.busreservation.tripservice.model.Bus;
import com.busreservation.tripservice.model.Seat;
import com.busreservation.tripservice.repository.BusRepository;
import com.busreservation.tripservice.service.SeatService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class SeatServiceImpl implements SeatService {

    private final SeatDao seatDao;
    private final BusRepository busRepository;
    private final SeatMapper seatMapper;

    @Override
    public SeatResponse createSeat(UUID busId, SeatRequest request) {
        log.info("SeatServiceImpl::createSeat::init - Creating seat for bus: {}", busId);
        Bus bus = busRepository.findById(busId)
                .orElseThrow(() -> new IllegalArgumentException("Bus not found with ID: " + busId));

        String seatNumber = request.getSeatNumber()
                .trim()
                .toUpperCase();

        if (seatDao.existsByBusIdAndSeatNumber(busId, seatNumber)) {
            throw new IllegalArgumentException("Seat number already exists in this bus: " + seatNumber);
        }
        Seat seat = seatMapper.toEntity(request, bus);
        Seat savedSeat = seatDao.save(seat);
        log.info("SeatServiceImpl::createSeat::ends - Seat created: {}", savedSeat.getSeatId());
        return seatMapper.toResponse(savedSeat);
    }

    @Override
    public List<SeatResponse> getSeatsByBusId(UUID busId) {
        log.info("SeatServiceImpl::getSeatsByBusId::init - Fetching seats for bus: {}", busId);
        if (!busRepository.existsById(busId)) {
            throw new IllegalArgumentException("Bus not found with ID: " + busId);
        }
        List<SeatResponse> responses = seatDao.findAllByBusId(busId)
                .stream()
                .map(seatMapper::toResponse)
                .toList();

        log.info("SeatServiceImpl::getSeatsByBusId::ends - Retrieved {} seats", responses.size());
        return responses;
    }

    @Override
    public SeatResponse getSeatById(UUID seatId) {
        log.info("SeatServiceImpl::getSeatById::init - Fetching seat: {}", seatId);
        Seat seat = seatDao.findById(seatId)
                .orElseThrow(() -> new SeatNotFoundException(seatId));
        log.info("SeatServiceImpl::getSeatById::ends - Seat retrieved: {}", seatId);
        return seatMapper.toResponse(seat);
    }

    @Override
    public SeatResponse updateSeat(UUID seatId, SeatRequest request) {
        log.info("SeatServiceImpl::updateSeat::init - Updating seat: {}", seatId);
        Seat seat = seatDao.findById(seatId)
                .orElseThrow(() -> new SeatNotFoundException(seatId));
        String seatNumber = request.getSeatNumber()
                .trim()
                .toUpperCase();
        UUID busId = seat.getBus().getBusId();
        if (seatDao.existsByBusIdAndSeatNumberAndSeatIdNot(
                busId, seatNumber, seatId)) {
            throw new IllegalArgumentException(
                    "Another seat already uses this number: " + seatNumber
            );
        }
        seatMapper.updateEntity(seat, request);
        Seat updatedSeat = seatDao.save(seat);
        log.info("SeatServiceImpl::updateSeat::ends - Seat updated: {}", seatId);
        return seatMapper.toResponse(updatedSeat);
    }

    @Override
    public void deleteSeat(UUID seatId) {
        log.info("SeatServiceImpl::deleteSeat::init - Deleting seat: {}", seatId);
        Seat seat = seatDao.findById(seatId)
                .orElseThrow(() -> new SeatNotFoundException(seatId));
        seatDao.delete(seat);
        log.info("SeatServiceImpl::deleteSeat::ends - Seat deleted: {}", seatId);
    }
}
