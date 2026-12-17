package com.busreservation.tripservice.dao;

import com.busreservation.tripservice.model.TripStop;

import java.time.Instant;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TripStopDao {

    List<TripStop> saveAll(List<TripStop> tripStops);

    Optional<TripStop> findById(UUID tripStopId);

    List<TripStop> findByTripId(UUID tripId);

    boolean existsByTripId(UUID tripId);

    void delete(TripStop tripStop);

    List<TripStop> findSourceStopsForSearch(UUID stopId, Instant startTime, Instant endTime);

    List<TripStop> findDestinationStopsForSearch(Collection<UUID> tripIds, UUID stopId);
}
