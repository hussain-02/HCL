package com.busreservation.tripservice.dao.impl;

import com.busreservation.tripservice.dao.StopDao;
import com.busreservation.tripservice.dto.response.StopResponse;
import com.busreservation.tripservice.model.Stop;
import com.busreservation.tripservice.repository.StopRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class StopDaoImpl implements StopDao {

    private final StopRepository stopRepository;

    @Override
    public Stop save(Stop stop) {
        log.info("StopDaoImpl :: save() :: Init :: create stop name {}", stop.getStopName());
        Stop savedStop = stopRepository.save(stop);
        log.info("StopDaoImpl :: save() :: Init :: create stop name {}", stop.getStopName());
        return savedStop;
    }

    @Override
    public Optional<Stop> getStopById(UUID stopId) {
        log.info("StopDaoImpl :: getStopById() :: Init :: Get stop by Id : {}",stopId);
        Optional<Stop> stop = stopRepository.findById(stopId);
        log.info("StopDaoImpl :: getStopById() :: Ends :: Get stop by Id : {}",stopId);
        return stop;
    }

    @Override
    public List<Stop> getAllResponse() {
        log.info("StopDaoImpl :: getAllStops() :: Init :: Get all stops " );
        List<Stop> stops = stopRepository.findAll();
        log.info("StopDaoImpl :: getAllStops() :: Init :: Get all stops " );
        return  stops;
    }

    @Override
    public void delete(UUID stopId) {
        log.info("StopDaoImpl :: delete() :: Init :: delete stop by Id : {}",stopId);
        stopRepository.deleteById(stopId);
        log.info("StopDaoImpl :: delete() :: Init :: delete stop by Id : {}",stopId);

    }
}
