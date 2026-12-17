package com.busreservation.tripservice.service.impl;

import com.busreservation.tripservice.dao.BusDao;
import com.busreservation.tripservice.dto.request.BusRequest;
import com.busreservation.tripservice.dto.response.BusResponse;
import com.busreservation.tripservice.mapper.BusMapper;
import com.busreservation.tripservice.model.Bus;
import com.busreservation.tripservice.service.BusService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;


@Slf4j
@Service
@RequiredArgsConstructor
public class BusServiceImpl implements BusService {

    private final BusDao busDao;
    private final BusMapper busMapper;

    @Override
    public BusResponse createBus(BusRequest request) {
        log.info("BusServiceImpl :: createBus() :: Init");
        if (busDao.existsByBusNumber(request.getBusNumber())) {
            throw new IllegalArgumentException("Bus number already exists");
        }
        if (request.getRegistrationNumber() != null
                && !request.getRegistrationNumber().isBlank()
                && busDao.existsByRegistrationNumber(request.getRegistrationNumber())) {
            throw new IllegalArgumentException("Registration number already exists");
        }

        Bus bus = busMapper.toEntity(request);
        Bus savedBus = busDao.save(bus);
        BusResponse response = busMapper.toResponse(savedBus);
        log.info("BusServiceImpl :: createBus() :: Ends");
        return response;
    }

    @Override
    public BusResponse getBusById(UUID busId) {
        log.info("BusServiceImpl :: getBusById() :: Init");
        Bus bus = busDao.getBusById(busId)
                .orElseThrow(() -> new IllegalArgumentException("Bus not found: " + busId));
        BusResponse response = busMapper.toResponse(bus);
        log.info("BusServiceImpl :: getBusById() :: Ends");
        return response;
    }

    @Override
    public List<BusResponse> getAllBuses() {
        log.info("BusServiceImpl :: getAllBuses() :: Init");
        List<BusResponse> responses = busDao.getAllBuses()
                .stream()
                .map(busMapper::toResponse)
                .toList();
        log.info("BusServiceImpl :: getAllBuses() :: Ends");
        return responses;
    }

    @Override
    public BusResponse updateBus(UUID busId, BusRequest request) {
        log.info("BusServiceImpl :: updateBus() :: Init");
        Bus existingBus = busDao.getBusById(busId)
                .orElseThrow(() -> new IllegalArgumentException("Bus not found: " + busId));
        if (!existingBus.getBusNumber().equals(request.getBusNumber())
                && busDao.existsByBusNumber(request.getBusNumber())) {
            throw new IllegalArgumentException("Bus number already exists");
        }

        String newRegistration = request.getRegistrationNumber();
        if (newRegistration != null && !newRegistration.isBlank()
                && !newRegistration.equals(existingBus.getRegistrationNumber())
                && busDao.existsByRegistrationNumber(newRegistration)) {
            throw new IllegalArgumentException("Registration number already exists");
        }

        busMapper.updateEntity(request, existingBus);
        Bus updatedBus = busDao.save(existingBus);
        BusResponse response = busMapper.toResponse(updatedBus);
        log.info("BusServiceImpl :: updateBus() :: Ends");
        return response;
    }

    @Override
    public void deleteBus(UUID busId) {
        log.info("BusServiceImpl :: deleteBus() :: Init");
        Bus existingBus = busDao.getBusById(busId)
                .orElseThrow(() -> new IllegalArgumentException("Bus not found: " + busId));
        busDao.delete(existingBus.getBusId());
        log.info("BusServiceImpl :: deleteBus() :: Ends");
    }
}

