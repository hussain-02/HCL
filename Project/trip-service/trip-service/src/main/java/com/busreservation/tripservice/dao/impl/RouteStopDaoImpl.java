package com.busreservation.tripservice.dao.impl;

import com.busreservation.tripservice.dao.RouteStopDao;
import com.busreservation.tripservice.model.RouteStop;
import com.busreservation.tripservice.repository.RouteStopRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class RouteStopDaoImpl implements RouteStopDao {

    private final RouteStopRepository routeStopRepository;

    @Override
    public RouteStop save(RouteStop routeStop) {
        return routeStopRepository.save(routeStop);
    }

    @Override
    public Optional<RouteStop> findById(UUID routeStopId) {
        return routeStopRepository.findById(routeStopId);
    }

    @Override
    public List<RouteStop> findAllByRouteId(UUID routeId) {
        return routeStopRepository.findByRoute_RouteIdOrderByStopOrderAsc(routeId);
    }

    @Override
    public boolean existsByRouteAndStop(UUID routeId, UUID stopId) {
        return routeStopRepository.existsByRoute_RouteIdAndStop_StopId(routeId, stopId);
    }

    @Override
    public boolean existsByRouteAndOrder(UUID routeId, Integer stopOrder) {
        return routeStopRepository.existsByRoute_RouteIdAndStopOrder(routeId, stopOrder);
    }

    @Override
    public boolean existsByRouteAndStopExcludingId(UUID routeId, UUID stopId, UUID routeStopId) {
        return routeStopRepository.existsByRoute_RouteIdAndStop_StopIdAndRouteStopIdNot(routeId, stopId, routeStopId);
    }

    @Override
    public boolean existsByRouteAndOrderExcludingId(UUID routeId, Integer stopOrder, UUID routeStopId) {
        return routeStopRepository.existsByRoute_RouteIdAndStopOrderAndRouteStopIdNot(routeId, stopOrder, routeStopId);
    }

    @Override
    public void delete(RouteStop routeStop) {
        routeStopRepository.delete(routeStop);
    }
}