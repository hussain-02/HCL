package com.busreservation.tripservice.mapper;

import com.busreservation.tripservice.dto.request.RouteRequest;
import com.busreservation.tripservice.dto.response.RouteResponse;
import com.busreservation.tripservice.model.Route;
import org.springframework.stereotype.Component;

@Component
public class RouteMapper {

    public Route toEntity(RouteRequest request) {

        Route route = new Route();

        route.setRouteName(request.getRouteName());
        route.setDistanceKm(request.getDistanceKm());
        route.setRouteStatus(request.getRouteStatus());

        return route;
    }

    public RouteResponse toResponse(Route route) {

        return new RouteResponse(
                route.getRouteId(),
                route.getRouteName(),

                route.getSourceStop().getStopId(),
                route.getSourceStop().getStopName(),

                route.getDestinationStop().getStopId(),
                route.getDestinationStop().getStopName(),

                route.getDistanceKm(),
                route.getRouteStatus()
        );
    }
}
