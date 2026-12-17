package com.busreservation.tripservice.controller;

import com.busreservation.tripservice.constants.EndpointConstants;
import com.busreservation.tripservice.dto.request.RouteStopRequest;
import com.busreservation.tripservice.dto.response.RouteStopResponse;
import com.busreservation.tripservice.service.RouteStopService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(EndpointConstants.BASE_URL + EndpointConstants.ROUTES)
@RequiredArgsConstructor
@Slf4j
public class RouteStopController {

    private final RouteStopService routeStopService;

    @PostMapping(EndpointConstants.CREATE_ROUTE_STOP)
    public ResponseEntity<RouteStopResponse> createRouteStop(@PathVariable UUID routeId, @Valid @RequestBody RouteStopRequest request) {
        log.info("RouteStopController::createRouteStop::init");
        RouteStopResponse response = routeStopService.createRouteStop(routeId, request);
        log.info("RouteStopController::createRouteStop::ends");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping(EndpointConstants.GET_ROUTE_STOPS)
    public ResponseEntity<List<RouteStopResponse>> getRouteStops(@PathVariable UUID routeId) {
        log.info("RouteStopController::getRouteStops::init");
        List<RouteStopResponse> response = routeStopService.getRouteStops(routeId);
        log.info("RouteStopController::getRouteStops::ends");
        return ResponseEntity.ok(response);
    }

    @GetMapping(EndpointConstants.GET_ROUTE_STOP_BY_ID)
    public ResponseEntity<RouteStopResponse> getRouteStopById(@PathVariable UUID routeStopId) {
        log.info("RouteStopController::getRouteStopById::init");
        RouteStopResponse response = routeStopService.getRouteStopById(routeStopId);
        log.info("RouteStopController::getRouteStopById::ends");
        return ResponseEntity.ok(response);
    }

    @PutMapping(EndpointConstants.UPDATE_ROUTE_STOP)
    public ResponseEntity<RouteStopResponse> updateRouteStop(@PathVariable UUID routeStopId, @Valid @RequestBody RouteStopRequest request) {
        log.info("RouteStopController::updateRouteStop::init");
        RouteStopResponse response = routeStopService.updateRouteStop(routeStopId, request);
        log.info("RouteStopController::updateRouteStop::ends");
        return ResponseEntity.ok(response);
    }

    @DeleteMapping(EndpointConstants.DELETE_ROUTE_STOP)
    public ResponseEntity<Void> deleteRouteStop(@PathVariable UUID routeStopId) {
        log.info("RouteStopController::deleteRouteStop::init");
        routeStopService.deleteRouteStop(routeStopId);
        log.info("RouteStopController::deleteRouteStop::ends");
        return ResponseEntity.noContent().build();
    }
}