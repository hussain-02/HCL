package com.busreservation.tripservice.dao;

import com.busreservation.tripservice.model.RouteStop;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RouteStopDao {

    RouteStop save(RouteStop routeStop);

    Optional<RouteStop> findById(UUID routeStopId);

    List<RouteStop> findAllByRouteId(UUID routeId);

    boolean existsByRouteAndStop(UUID routeId, UUID stopId);

    boolean existsByRouteAndOrder(UUID routeId, Integer stopOrder);

    boolean existsByRouteAndStopExcludingId(UUID routeId, UUID stopId, UUID routeStopId);

    boolean existsByRouteAndOrderExcludingId(UUID routeId, Integer stopOrder, UUID routeStopId);

    void delete(RouteStop routeStop);
}