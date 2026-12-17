package com.busreservation.tripservice.service;

import com.busreservation.tripservice.dto.request.RouteStopRequest;
import com.busreservation.tripservice.dto.response.RouteStopResponse;

import java.util.List;
import java.util.UUID;

public interface RouteStopService {

    RouteStopResponse createRouteStop(UUID routeId, RouteStopRequest request);

    List<RouteStopResponse> getRouteStops(UUID routeId);

    RouteStopResponse getRouteStopById(UUID routeStopId);

    RouteStopResponse updateRouteStop(UUID routeStopId, RouteStopRequest request);

    void deleteRouteStop(UUID routeStopId);
}