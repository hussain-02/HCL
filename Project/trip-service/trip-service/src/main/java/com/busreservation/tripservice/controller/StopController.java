package com.busreservation.tripservice.controller;

import com.busreservation.tripservice.constants.EndpointConstants;
import com.busreservation.tripservice.dto.request.StopRequest;
import com.busreservation.tripservice.dto.response.StopResponse;
import com.busreservation.tripservice.model.Stop;
import com.busreservation.tripservice.service.StopService;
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
@RequestMapping(EndpointConstants.BASE_URL)
public class StopController {

    private final StopService stopService;

    @PostMapping()
    public ResponseEntity<Stop> createStop(@Valid @RequestBody StopRequest request){
        log.info("StopController :: createStop() :: Init :: Creating Stop stop name : {}",request.getStopName());
        Stop stop = stopService.createStop(request);
        log.info("StopController :: createStop() :: Ends :: Creating Stop stop name : {}",request.getStopName());
        return ResponseEntity.status(HttpStatus.CREATED).body(stop);
    }

    @GetMapping(EndpointConstants.STOP_BY_ID)
    public ResponseEntity<Stop> getStopById(@PathVariable UUID stopId) {
        log.info("StopController :: getStopById() :: Init :: get Stop by Id : {}",stopId);
        Stop stop = stopService.getStopById(stopId);
        log.info("StopController :: getStopById() :: Ends :: get Stop by Id : {}",stopId);
        return ResponseEntity.ok(stop);
    }

    @GetMapping
    public ResponseEntity<List<Stop>> getAllStops() {
        log.info("StopController :: getAllStops() :: Init :: getting All Stops ");
        List<Stop> stopResponses = stopService.getAllStops();
        log.info("StopController :: getAllStops() :: Ends :: get All Stops count : {} ",stopResponses.size());
        return ResponseEntity.ok().body(stopResponses);
    }

    @PutMapping(EndpointConstants.STOP_BY_ID)
    public ResponseEntity<StopResponse> updateStop(
            @PathVariable UUID stopId,
            @Valid @RequestBody StopRequest request) {
        log.info("StopController :: updateStop() :: Init :: Update Stop Id : {} ", stopId);
        StopResponse response = stopService.updateStop(stopId, request);
        log.info("StopController :: updateStop() :: Ends :: Update Stop Id : {} ", stopId);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping(EndpointConstants.STOP_BY_ID)
    public void deleteStop(@PathVariable UUID stopId) {
         log.info("StopController :: deleteStop() :: Init :: Delete Stop Id : {} ", stopId);
         stopService.deleteStop(stopId);
         log.info("StopController :: deleteStop() :: Ends :: Delete Stop Id : {} ", stopId);
    }

}
