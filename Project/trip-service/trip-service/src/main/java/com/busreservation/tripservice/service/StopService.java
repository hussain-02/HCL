package com.busreservation.tripservice.service;

import com.busreservation.tripservice.dto.request.StopRequest;
import com.busreservation.tripservice.dto.response.StopResponse;
import com.busreservation.tripservice.model.Stop;
import jakarta.validation.Valid;

import java.util.List;
import java.util.UUID;

public interface StopService {
    Stop createStop(@Valid StopRequest request);

    Stop getStopById(UUID stopId);

    List<Stop> getAllStops();

    StopResponse updateStop(UUID stopId, StopRequest request);

    void deleteStop(UUID stopId);
}
