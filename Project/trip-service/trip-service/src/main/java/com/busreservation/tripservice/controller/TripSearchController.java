package com.busreservation.tripservice.controller;

import com.busreservation.tripservice.dto.response.TripSearchResponse;
import com.busreservation.tripservice.service.TripSearchService;
import com.busreservation.tripservice.constants.EndpointConstants;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointConstants.BASE_URL)
public class TripSearchController {

    private final TripSearchService tripSearchService;

    @GetMapping("/search")
    public ResponseEntity<List<TripSearchResponse>> searchTrips(@RequestParam UUID sourceStopId, @RequestParam UUID destinationStopId, @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate journeyDate) {
        log.info("TripSearchController :: searchTrips :: Init");
        List<TripSearchResponse> response = tripSearchService.searchTrips(sourceStopId, destinationStopId, journeyDate);
        log.info("TripSearchController :: searchTrips :: Ends");
        return ResponseEntity.ok(response);
    }
}
