package com.busreservation.bookingservice.service;

import com.busreservation.bookingservice.dto.request.SeatHoldRequest;
import com.busreservation.bookingservice.dto.response.SeatHoldResponse;

import java.util.UUID;

public interface SeatHoldService {

    SeatHoldResponse holdSeats(SeatHoldRequest request);

    SeatHoldResponse getHold(UUID holdGroupId);

    SeatHoldResponse releaseHold(UUID holdGroupId);
}