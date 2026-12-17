package com.busreservation.tripservice.service.impl;

import com.busreservation.tripservice.dao.RouteStopDao;
import com.busreservation.tripservice.dto.request.RouteStopRequest;
import com.busreservation.tripservice.dto.response.RouteStopResponse;
import com.busreservation.tripservice.mapper.RouteStopMapper;
import com.busreservation.tripservice.model.Route;
import com.busreservation.tripservice.model.RouteStop;
import com.busreservation.tripservice.model.Stop;
import com.busreservation.tripservice.repository.RouteRepository;
import com.busreservation.tripservice.repository.StopRepository;
import com.busreservation.tripservice.service.RouteStopService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class RouteStopServiceImpl implements RouteStopService {

    private final RouteStopDao routeStopDao;
    private final RouteRepository routeRepository;
    private final StopRepository stopRepository;
    private final RouteStopMapper routeStopMapper;

    @Override
    public RouteStopResponse createRouteStop(UUID routeId, RouteStopRequest request) {
        log.info("RouteStopServiceImpl::createRouteStop::init");
        Route route = getRoute(routeId);
        Stop stop = getStop(request.getStopId());

        validateDuplicateStop(routeId, request.getStopId());
        validateDuplicateOrder(routeId, request.getStopOrder());

        RouteStop routeStop = new RouteStop();
        routeStop.setRoute(route);
        routeStop.setStop(stop);
        routeStop.setStopOrder(request.getStopOrder());

        RouteStop savedRouteStop = routeStopDao.save(routeStop);
        log.info("RouteStopServiceImpl::createRouteStop::ends");
        return routeStopMapper.toResponse(savedRouteStop);
    }

    @Override
    public List<RouteStopResponse> getRouteStops(UUID routeId) {
        log.info("RouteStopServiceImpl::getRouteStops::init");
        getRoute(routeId);
        List<RouteStopResponse> response = routeStopDao.findAllByRouteId(routeId)
                .stream()
                .map(routeStopMapper::toResponse)
                .toList();
        log.info("RouteStopServiceImpl::getRouteStops::ends");
        return response;
    }

    @Override
    public RouteStopResponse getRouteStopById(UUID routeStopId) {
        log.info("RouteStopServiceImpl::getRouteStopById::init");
        RouteStop routeStop = getRouteStop(routeStopId);
        log.info("RouteStopServiceImpl::getRouteStopById::ends");
        return routeStopMapper.toResponse(routeStop);
    }

    @Override
    public RouteStopResponse updateRouteStop(UUID routeStopId, RouteStopRequest request) {
        log.info("RouteStopServiceImpl::updateRouteStop::init");
        RouteStop routeStop = getRouteStop(routeStopId);
        UUID routeId = routeStop.getRoute().getRouteId();
        Stop stop = getStop(request.getStopId());
        if (routeStopDao.existsByRouteAndStopExcludingId(routeId, request.getStopId(), routeStopId)) {
            throw new IllegalArgumentException("This stop already exists in the route");
        }

        if (routeStopDao.existsByRouteAndOrderExcludingId(routeId, request.getStopOrder(), routeStopId)) {
            throw new IllegalArgumentException("This stop order is already assigned in the route");
        }

        routeStop.setStop(stop);
        routeStop.setStopOrder(request.getStopOrder());
        RouteStop updatedRouteStop = routeStopDao.save(routeStop);
        log.info("RouteStopServiceImpl::updateRouteStop::ends");
        return routeStopMapper.toResponse(updatedRouteStop);
    }

    @Override
    public void deleteRouteStop(UUID routeStopId) {
        log.info("RouteStopServiceImpl::deleteRouteStop::init");
        RouteStop routeStop = getRouteStop(routeStopId);
        routeStopDao.delete(routeStop);
        log.info("RouteStopServiceImpl::deleteRouteStop::ends");
    }

    private Route getRoute(UUID routeId) {
        return routeRepository.findById(routeId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Route not found: " + routeId));
    }

    private Stop getStop(UUID stopId) {

        return stopRepository.findById(stopId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Stop not found: " + stopId));
    }

    private RouteStop getRouteStop(UUID routeStopId) {

        return routeStopDao.findById(routeStopId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "RouteStop not found: " + routeStopId));
    }

    private void validateDuplicateStop(UUID routeId, UUID stopId) {

        if (routeStopDao.existsByRouteAndStop(routeId, stopId)) {
            throw new IllegalArgumentException("This stop is already assigned to this route");
        }
    }

    private void validateDuplicateOrder(UUID routeId, Integer stopOrder) {

        if (routeStopDao.existsByRouteAndOrder(routeId, stopOrder)) {
            throw new IllegalArgumentException("This stop order is already assigned to this route");
        }
    }
}