package com.busreservation.tripservice.controller;

import com.busreservation.tripservice.constants.EndpointConstants;
import com.busreservation.tripservice.dto.request.BusRequest;
import com.busreservation.tripservice.dto.response.BusResponse;
import com.busreservation.tripservice.service.BusService;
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
@RequestMapping(EndpointConstants.BASE_URL + EndpointConstants.BUSES)
public class BusController {

    private final BusService busService;

    @PostMapping
    public ResponseEntity<BusResponse> createBus(@Valid @RequestBody BusRequest request) {
        log.info("BusController :: createBus() :: Init");
        BusResponse response = busService.createBus(request);
        log.info("BusController :: createBus() :: Ends");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping(EndpointConstants.BUS_BY_ID)
    public ResponseEntity<BusResponse> getBusById(@PathVariable UUID busId) {
        log.info("BusController :: getBusById() :: Init");
        BusResponse response = busService.getBusById(busId);
        log.info("BusController :: getBusById() :: Ends");
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<BusResponse>> getAllBuses() {
        log.info("BusController :: getAllBuses() :: Init");
        List<BusResponse> responses = busService.getAllBuses();
        log.info("BusController :: getAllBuses() :: Ends");
        return ResponseEntity.ok(responses);
    }

    @PutMapping(EndpointConstants.BUS_BY_ID)
    public ResponseEntity<BusResponse> updateBus(@PathVariable UUID busId,@Valid @RequestBody BusRequest request) {
        log.info("BusController :: updateBus() :: Init");
        BusResponse response = busService.updateBus(busId, request);
        log.info("BusController :: updateBus() :: Ends");
        return ResponseEntity.ok(response);
    }

    @DeleteMapping(EndpointConstants.BUS_BY_ID)
    public ResponseEntity<Void> deleteBus(@PathVariable UUID busId) {
        log.info("BusController :: deleteBus() :: Init");
        busService.deleteBus(busId);
        log.info("BusController :: deleteBus() :: Ends");
        return ResponseEntity.noContent().build();
    }
}
