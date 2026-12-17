package com.busreservation.tripservice.dao.impl;

import com.busreservation.tripservice.dao.TripStopDao;
import com.busreservation.tripservice.model.TripStop;
import com.busreservation.tripservice.repository.TripStopRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
@Slf4j
public class TripStopDaoImpl implements TripStopDao {

    private final TripStopRepository tripStopRepository;

    @Override
    public List<TripStop> saveAll(List<TripStop> tripStops) {
        log.info("TripStopDaoImpl :: saveAll :: Init");
        List<TripStop> savedTripStops = tripStopRepository.saveAll(tripStops);
        log.info("TripStopDaoImpl :: saveAll :: Ends");
        return savedTripStops;
    }

    @Override
    public Optional<TripStop> findById(UUID tripStopId) {
        log.info("TripStopDaoImpl :: findById :: Init");
        Optional<TripStop> result = tripStopRepository.findById(tripStopId);
        log.info("TripStopDaoImpl :: findById :: Ends");
        return result;
    }

    @Override
    public List<TripStop> findByTripId(UUID tripId) {
        log.info("TripStopDaoImpl :: findByTripId :: Init");
        List<TripStop> result = tripStopRepository.findByTrip_TripIdOrderByStopOrderAsc(tripId);
        log.info("TripStopDaoImpl :: findByTripId :: Ends");
        return result;
    }

    @Override
    public boolean existsByTripId(UUID tripId) {
        log.info("TripStopDaoImpl :: existsByTripId :: Init");
        boolean result = tripStopRepository.existsByTrip_TripId(tripId);
        log.info("TripStopDaoImpl :: existsByTripId :: Ends");
        return result;
    }

    @Override
    public void delete(TripStop tripStop) {
        log.info("TripStopDaoImpl :: delete :: Init");
        tripStopRepository.delete(tripStop);
        log.info("TripStopDaoImpl :: delete :: Ends");
    }

    @Override
    public List<TripStop> findSourceStopsForSearch(UUID stopId, Instant startTime, Instant endTime) {

        log.info("TripStopDaoImpl :: findSourceStopsForSearch :: Init");

        List<TripStop> response = tripStopRepository.findByStop_StopIdAndDepartureTimeGreaterThanEqualAndDepartureTimeLessThan(stopId, startTime, endTime);

        log.info("TripStopDaoImpl :: findSourceStopsForSearch :: Ends");

        return response;
    }

    @Override
    public List<TripStop> findDestinationStopsForSearch(Collection<UUID> tripIds, UUID stopId) {

        log.info("TripStopDaoImpl :: findDestinationStopsForSearch :: Init");

        List<TripStop> response = tripStopRepository.findByTrip_TripIdInAndStop_StopId(tripIds, stopId);

        log.info("TripStopDaoImpl :: findDestinationStopsForSearch :: Ends");

        return response;
    }


}
