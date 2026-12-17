package com.busreservation.tripservice.service;

import com.busreservation.tripservice.dto.request.RouteRequest;
import com.busreservation.tripservice.dto.response.RouteResponse;
import java.util.List;
import java.util.UUID;

public interface RouteService {

    RouteResponse createRoute(RouteRequest request);

    RouteResponse getRouteById(UUID routeId);

    List<RouteResponse> getAllRoutes();

    RouteResponse updateRoute(UUID routeId, RouteRequest request);

    void deleteRoute(UUID routeId);
}

