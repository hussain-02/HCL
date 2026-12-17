
package com.busreservation.tripservice.dao;

import com.busreservation.tripservice.model.Bus;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BusDao {

    Bus save(Bus bus);

    Optional<Bus> getBusById(UUID busId);

    List<Bus> getAllBuses();

    void delete(UUID busId);

    boolean existsByBusNumber(String busNumber);

    boolean existsByRegistrationNumber(String registrationNumber);
}
