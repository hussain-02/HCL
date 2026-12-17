package com.busreservation.tripservice.dao.impl;

import com.busreservation.tripservice.dao.RouteDao;
import com.busreservation.tripservice.model.Route;
import com.busreservation.tripservice.repository.RouteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Repository
@RequiredArgsConstructor
public class RouteDaoImpl implements RouteDao {

    private final RouteRepository routeRepository;

    @Override
    public Route save(Route route) {
        log.info("RouteDaoImpl :: save() :: Init :: Route name: {}",route.getRouteName());
        Route savedRoute = routeRepository.save(route);
        log.info("RouteDaoImpl :: save() :: Ends :: Route ID: {}",savedRoute.getRouteId());
        return savedRoute;
    }

    @Override
    public Optional<Route> getRouteById(UUID routeId) {
        log.info("RouteDaoImpl :: getRouteById() :: Init :: Route ID: {}",routeId);
        Optional<Route> route = routeRepository.findById(routeId);
        log.info("RouteDaoImpl :: getRouteById() :: Ends :: Found: {}",route.isPresent());
        return route;
    }

    @Override
    public List<Route> getAllRoutes() {
       log.info("RouteDaoImpl :: getAllRoutes() :: Init");
        List<Route> routes = routeRepository.findAll();
        log.info("RouteDaoImpl :: getAllRoutes() :: Ends :: Count: {}",routes.size());
        return routes;
    }

    @Override
    public void delete(UUID routeId) {
        log.info("RouteDaoImpl :: delete() :: Init :: Route ID: {}",routeId);
        routeRepository.deleteById(routeId);
        log.info("RouteDaoImpl :: delete() :: Ends :: Route ID: {}",routeId);
    }
}

