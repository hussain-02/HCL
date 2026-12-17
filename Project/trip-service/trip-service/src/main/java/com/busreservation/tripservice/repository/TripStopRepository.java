package com.busreservation.tripservice.repository;

import com.busreservation.tripservice.model.TripStop;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

public interface TripStopRepository extends JpaRepository<TripStop, UUID> {

    List<TripStop> findByTrip_TripIdOrderByStopOrderAsc(UUID tripId);

    boolean existsByTrip_TripId(UUID tripId);

    boolean existsByTrip_TripIdAndStop_StopId(UUID tripId, UUID stopId);

    // Find source stops whose departure falls within the requested date.
    @EntityGraph(attributePaths = {"trip", "trip.route", "trip.bus"})
    List<TripStop> findByStop_StopIdAndDepartureTimeGreaterThanEqualAndDepartureTimeLessThan(UUID stopId, Instant startTime, Instant endTime);

    // Find destination stops among the candidate trips.
    List<TripStop> findByTrip_TripIdInAndStop_StopId(Collection<UUID> tripIds, UUID stopId);
}
