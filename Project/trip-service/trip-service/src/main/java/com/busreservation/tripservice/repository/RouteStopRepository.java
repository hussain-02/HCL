package com.busreservation.tripservice.repository;

import com.busreservation.tripservice.model.RouteStop;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface RouteStopRepository extends JpaRepository<RouteStop, UUID> {

    List<RouteStop> findByRoute_RouteIdOrderByStopOrderAsc(UUID routeId);

    boolean existsByRoute_RouteIdAndStop_StopId(UUID routeId, UUID stopId);

    boolean existsByRoute_RouteIdAndStopOrder(UUID routeId, Integer stopOrder);

    boolean existsByRoute_RouteIdAndStop_StopIdAndRouteStopIdNot(UUID routeId, UUID stopId, UUID routeStopId);

    boolean existsByRoute_RouteIdAndStopOrderAndRouteStopIdNot(UUID routeId, Integer stopOrder, UUID routeStopId);
}