package com.busreservation.bookingservice.controller;

import com.busreservation.bookingservice.dto.request.SeatHoldRequest;
import com.busreservation.bookingservice.dto.response.SeatHoldResponse;
import com.busreservation.bookingservice.service.SeatHoldService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/booking/seat-holds")
@RequiredArgsConstructor
public class SeatHoldController {

    private final SeatHoldService seatHoldService;

    @PostMapping
    public SeatHoldResponse holdSeats(
            @Valid @RequestBody SeatHoldRequest request
    ) {
        return seatHoldService.holdSeats(request);
    }

    @GetMapping("/{holdGroupId}")
    public SeatHoldResponse getHold(
            @PathVariable UUID holdGroupId
    ) {
        return seatHoldService.getHold(holdGroupId);
    }

    @DeleteMapping("/{holdGroupId}")
    public SeatHoldResponse releaseHold(
            @PathVariable UUID holdGroupId
    ) {
        return seatHoldService.releaseHold(holdGroupId);
    }

}