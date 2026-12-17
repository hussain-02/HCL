
package com.busreservation.tripservice.controller;

import com.busreservation.tripservice.constants.EndpointConstants;
import com.busreservation.tripservice.dto.request.SeatRequest;
import com.busreservation.tripservice.dto.response.SeatResponse;
import com.busreservation.tripservice.service.SeatService;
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
@RequestMapping(EndpointConstants.BASE_URL + EndpointConstants.SEATS)
public class SeatController {

    private final SeatService seatService;

    @PostMapping(EndpointConstants.CREATE_SAET)
    public ResponseEntity<SeatResponse> createSeat(@PathVariable UUID busId, @Valid @RequestBody SeatRequest request) {
        log.info("SeatController::createSeat::init - Received create seat request");
        SeatResponse response = seatService.createSeat(busId, request);
        log.info("SeatController::createSeat::ends - Seat creation request completed");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping(EndpointConstants.GET_SEAT_BY_BUS_ID)
    public ResponseEntity<List<SeatResponse>> getSeatsByBusId(@PathVariable UUID busId) {
        log.info("SeatController::getSeatsByBusId::init - Received list seats request");
        List<SeatResponse> response = seatService.getSeatsByBusId(busId);
        log.info("SeatController::getSeatsByBusId::ends - Seat list request completed");
        return ResponseEntity.ok(response);
    }

    @GetMapping(EndpointConstants.SEAT_BY_ID)
    public ResponseEntity<SeatResponse> getSeatById(@PathVariable UUID seatId) {
        log.info("SeatController::getSeatById::init - Received get seat request");
        SeatResponse response = seatService.getSeatById(seatId);
        log.info("SeatController::getSeatById::ends - Get seat request completed");
        return ResponseEntity.ok(response);
    }

    @PutMapping(EndpointConstants.UPDATE_SEAT_BY_ID)
    public ResponseEntity<SeatResponse> updateSeat(@PathVariable UUID seatId, @Valid @RequestBody SeatRequest request) {
        log.info("SeatController::updateSeat::init - Received update seat request");
        SeatResponse response = seatService.updateSeat(seatId, request);
        log.info("SeatController::updateSeat::ends - Update seat request completed");
        return ResponseEntity.ok(response);
    }

    @DeleteMapping(EndpointConstants.DELETE_SEAT_BY_ID)
    public ResponseEntity<Void> deleteSeat(@PathVariable UUID seatId) {
        log.info("SeatController::deleteSeat::init - Received delete seat request");
        seatService.deleteSeat(seatId);
        log.info("SeatController::deleteSeat::ends - Delete seat request completed");
        return ResponseEntity.noContent().build();
    }
}
