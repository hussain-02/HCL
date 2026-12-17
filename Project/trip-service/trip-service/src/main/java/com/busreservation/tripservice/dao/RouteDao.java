package com.busreservation.tripservice.dao;

import com.busreservation.tripservice.model.Route;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RouteDao {

    Route save(Route route);

    Optional<Route> getRouteById(UUID routeId);

    List<Route> getAllRoutes();

    void delete(UUID routeId);
}
