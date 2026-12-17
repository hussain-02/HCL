package com.busreservation.tripservice.service;

import com.busreservation.tripservice.dto.request.BusRequest;
import com.busreservation.tripservice.dto.response.BusResponse;
import java.util.List;
import java.util.UUID;

public interface BusService {

    BusResponse createBus(BusRequest request);

    BusResponse getBusById(UUID busId);

    List<BusResponse> getAllBuses();

    BusResponse updateBus(UUID busId, BusRequest request);

    void deleteBus(UUID busId);
}
