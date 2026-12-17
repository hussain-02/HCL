package com.busreservation.tripservice.mapper;

import com.busreservation.tripservice.dto.response.RouteStopResponse;
import com.busreservation.tripservice.model.RouteStop;
import org.springframework.stereotype.Component;

@Component
public class RouteStopMapper {

    public RouteStopResponse toResponse(RouteStop routeStop) {

        return RouteStopResponse.builder().routeStopId(routeStop.getRouteStopId())

                .routeId(routeStop.getRoute().getRouteId()).routeName(routeStop.getRoute().getRouteName())

                .stopId(routeStop.getStop().getStopId()).stopName(routeStop.getStop().getStopName()).city(routeStop.getStop().getCity()).state(routeStop.getStop().getState())

                .stopOrder(routeStop.getStopOrder()).build();
    }
}