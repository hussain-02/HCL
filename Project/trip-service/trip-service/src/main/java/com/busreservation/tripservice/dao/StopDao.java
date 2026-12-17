package com.busreservation.tripservice.dao;

import com.busreservation.tripservice.dto.response.StopResponse;
import com.busreservation.tripservice.model.Stop;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface StopDao {
    Stop save(Stop stop);

    Optional<Stop> getStopById(UUID stopId);

    List<Stop> getAllResponse();

    void delete(UUID stopId);
}
