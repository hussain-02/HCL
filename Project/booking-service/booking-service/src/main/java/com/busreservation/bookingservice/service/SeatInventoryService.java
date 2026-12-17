package com.busreservation.bookingservice.service;

import com.busreservation.bookingservice.dto.response.AvailableSeatResponse;

import java.util.List;
import java.util.UUID;

public interface SeatInventoryService {

    List<AvailableSeatResponse> getAvailableSeats(UUID tripId, UUID boardingTripStopId, UUID droppingTripStopId);

    void initializeInventory(UUID tripId);
}
