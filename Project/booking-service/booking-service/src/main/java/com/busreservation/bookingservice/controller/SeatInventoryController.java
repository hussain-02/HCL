package com.busreservation.bookingservice.controller;

import com.busreservation.bookingservice.dto.response.AvailableSeatResponse;
import com.busreservation.bookingservice.service.SeatInventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/booking/trips")
@RequiredArgsConstructor
public class SeatInventoryController {

    private final SeatInventoryService seatInventoryService;

    @GetMapping("/{tripId}/seats")
    public List<AvailableSeatResponse> getAvailableSeats(@PathVariable UUID tripId, @RequestParam UUID boardingTripStopId, @RequestParam UUID droppingTripStopId) {

        return seatInventoryService.getAvailableSeats(tripId, boardingTripStopId, droppingTripStopId);
    }
}