package com.busreservation.tripservice.controller;

import com.busreservation.tripservice.constants.EndpointConstants;
import com.busreservation.tripservice.dto.request.RouteRequest;
import com.busreservation.tripservice.dto.response.RouteResponse;
import com.busreservation.tripservice.service.RouteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointConstants.BASE_URL + EndpointConstants.ROUTES)
public class RouteController {

    private final RouteService routeService;

    @PostMapping
    public ResponseEntity<RouteResponse> createRoute(@Valid @RequestBody RouteRequest request) {
        log.info("RouteController :: createRoute() :: Init :: Route name: {}",request.getRouteName());
        RouteResponse response = routeService.createRoute(request);
        log.info("RouteController :: createRoute() :: Ends :: Route name: {}",request.getRouteName());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping(EndpointConstants.ROUTE_BY_ID)
    public ResponseEntity<RouteResponse> getRouteById(@PathVariable UUID routeId) {
        log.info("RouteController :: getRouteById() :: Init :: Route ID: {}",routeId);
        RouteResponse response = routeService.getRouteById(routeId);
        log.info("RouteController :: getRouteById() :: Ends :: Route ID: {}",routeId);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<RouteResponse>> getAllRoutes() {
        log.info("RouteController :: getAllRoutes() :: Init");
        List<RouteResponse> responses = routeService.getAllRoutes();
        log.info("RouteController :: getAllRoutes() :: Ends :: Count: {}",responses.size());
        return ResponseEntity.ok(responses);
    }

    @PutMapping(EndpointConstants.ROUTE_BY_ID)
    public ResponseEntity<RouteResponse> updateRoute(@PathVariable UUID routeId,@Valid @RequestBody RouteRequest request) {
        log.info("RouteController :: updateRoute() :: Init :: Route ID: {}",routeId);
        RouteResponse response = routeService.updateRoute(routeId, request);
        log.info("RouteController :: updateRoute() :: Ends :: Route ID: {}",routeId);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping(EndpointConstants.ROUTE_BY_ID)
    public ResponseEntity<Void> deleteRoute(@PathVariable UUID routeId) {
        log.info("RouteController :: deleteRoute() :: Init :: Route ID: {}",routeId);
        routeService.deleteRoute(routeId);
        log.info("RouteController :: deleteRoute() :: Ends :: Route ID: {}",routeId);
        return ResponseEntity.noContent().build();
    }
}

