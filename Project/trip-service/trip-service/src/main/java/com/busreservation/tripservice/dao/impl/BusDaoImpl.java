
package com.busreservation.tripservice.dao.impl;

import com.busreservation.tripservice.dao.BusDao;
import com.busreservation.tripservice.model.Bus;
import com.busreservation.tripservice.repository.BusRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Repository
@RequiredArgsConstructor
public class BusDaoImpl implements BusDao {

    private final BusRepository busRepository;

    @Override
    public Bus save(Bus bus) {
        log.info("BusDaoImpl :: save() :: Init");
        Bus savedBus = busRepository.save(bus);
        log.info("BusDaoImpl :: save() :: Ends");
        return savedBus;
    }

    @Override
    public Optional<Bus> getBusById(UUID busId) {
        log.info("BusDaoImpl :: getBusById() :: Init");
        Optional<Bus> bus = busRepository.findById(busId);
        log.info("BusDaoImpl :: getBusById() :: Ends");
        return bus;
    }

    @Override
    public List<Bus> getAllBuses() {
        log.info("BusDaoImpl :: getAllBuses() :: Init");
        List<Bus> buses = busRepository.findAll();
        log.info("BusDaoImpl :: getAllBuses() :: Ends");
        return buses;
    }

    @Override
    public void delete(UUID busId) {
        log.info("BusDaoImpl :: delete() :: Init");
        busRepository.deleteById(busId);
        log.info("BusDaoImpl :: delete() :: Ends");
    }

    @Override
    public boolean existsByBusNumber(String busNumber) {
        return busRepository.existsByBusNumber(busNumber);
    }

    @Override
    public boolean existsByRegistrationNumber(String registrationNumber) {
        return busRepository.existsByRegistrationNumber(registrationNumber);
    }
}
