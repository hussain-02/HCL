package com.busreservation.tripservice.service.impl;

import com.busreservation.tripservice.dao.RouteDao;
import com.busreservation.tripservice.dao.StopDao;
import com.busreservation.tripservice.dto.request.RouteRequest;
import com.busreservation.tripservice.dto.response.RouteResponse;
import com.busreservation.tripservice.mapper.RouteMapper;
import com.busreservation.tripservice.model.Route;
import com.busreservation.tripservice.model.Stop;
import com.busreservation.tripservice.service.RouteService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class RouteServiceImpl implements RouteService {

    private final RouteDao routeDao;
    private final StopDao stopDao;
    private final RouteMapper routeMapper;

    @Override
    public RouteResponse createRoute(RouteRequest request) {
        log.info("RouteServiceImpl :: createRoute() :: Init :: Route name: {}",request.getRouteName());

        // Fetch source stop
        Stop sourceStop = stopDao.getStopById(request.getSourceStopId())
                .orElseThrow(() ->new RuntimeException("Source stop not found: " + request.getSourceStopId()));
        // Fetch destination stop
        Stop destinationStop = stopDao.getStopById(request.getDestinationStopId())
                .orElseThrow(() ->new RuntimeException("Destination stop not found: " + request.getDestinationStopId()));

        // Validate source and destination
        validateSourceAndDestination(sourceStop, destinationStop);

        // Convert request into entity
        Route route = routeMapper.toEntity(request);

        // Assign source and destination
        route.setSourceStop(sourceStop);
        route.setDestinationStop(destinationStop);

        // Save route
        Route savedRoute = routeDao.save(route);
        log.info("RouteServiceImpl :: createRoute() :: Ends :: Route ID: {}",savedRoute.getRouteId());
        return routeMapper.toResponse(savedRoute);
    }

    @Override
    public RouteResponse getRouteById(UUID routeId) {
        log.info("RouteServiceImpl :: getRouteById() :: Init :: Route ID: {}",routeId);

        Route route = routeDao.getRouteById(routeId)
                .orElseThrow(() -> new RuntimeException("Route not found: " + routeId));
        RouteResponse response = routeMapper.toResponse(route);
        log.info("RouteServiceImpl :: getRouteById() :: Ends :: Route ID: {}",routeId);
        return response;
    }

    @Override
    public List<RouteResponse> getAllRoutes() {
        log.info("RouteServiceImpl :: getAllRoutes() :: Init");
        List<RouteResponse> responses = routeDao.getAllRoutes()
                .stream()
                .map(routeMapper::toResponse)
                .toList();
        log.info("RouteServiceImpl :: getAllRoutes() :: Ends :: Count: {}",responses.size());
        return responses;
    }

    @Override
    public RouteResponse updateRoute(UUID routeId, RouteRequest request) {
        log.info("RouteServiceImpl :: updateRoute() :: Init :: Route ID: {}",routeId);
        // Check whether route exists
        Route existingRoute = routeDao.getRouteById(routeId)
                .orElseThrow(() -> new RuntimeException("Route not found: " + routeId));

        // Check source stop
        Stop sourceStop = stopDao.getStopById(request.getSourceStopId())
                .orElseThrow(() -> new RuntimeException("Source stop not found: " + request.getSourceStopId()));

        // Check destination stop
        Stop destinationStop = stopDao.getStopById(request.getDestinationStopId())
                .orElseThrow(() -> new RuntimeException("Destination stop not found: " + request.getDestinationStopId()));

        validateSourceAndDestination(sourceStop, destinationStop);

        // Update existing entity
        existingRoute.setRouteName(request.getRouteName());
        existingRoute.setSourceStop(sourceStop);
        existingRoute.setDestinationStop(destinationStop);
        existingRoute.setDistanceKm(request.getDistanceKm());
        existingRoute.setRouteStatus(request.getRouteStatus());

        Route updatedRoute = routeDao.save(existingRoute);

        log.info("RouteServiceImpl :: updateRoute() :: Ends :: Route ID: {}",routeId);
        return routeMapper.toResponse(updatedRoute);
    }

    @Override
    public void deleteRoute(UUID routeId) {
        log.info("RouteServiceImpl :: deleteRoute() :: Init :: Route ID: {}",routeId);
        Route existingRoute = routeDao.getRouteById(routeId)
                .orElseThrow(() -> new RuntimeException("Route not found: " + routeId));
        routeDao.delete(existingRoute.getRouteId());
        log.info("RouteServiceImpl :: deleteRoute() :: Ends :: Route ID: {}",routeId);
    }

    private void validateSourceAndDestination(Stop sourceStop,Stop destinationStop) {
        if (sourceStop.getStopId().equals(destinationStop.getStopId())) {
            throw new IllegalArgumentException("Source stop and destination stop cannot be the same");
        }
    }
}
