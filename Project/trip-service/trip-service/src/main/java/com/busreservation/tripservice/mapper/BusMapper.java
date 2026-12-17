
package com.busreservation.tripservice.mapper;

import com.busreservation.tripservice.dto.request.BusRequest;
import com.busreservation.tripservice.dto.response.BusResponse;
import com.busreservation.tripservice.model.Bus;

import org.springframework.stereotype.Component;

@Component
public class BusMapper {

    public Bus toEntity(BusRequest request) {

        Bus bus = new Bus();

        bus.setOperatorId(request.getOperatorId());
        bus.setBusNumber(request.getBusNumber());
        bus.setBusType(request.getBusType());
        bus.setTotalSeats(request.getTotalSeats());
        bus.setRegistrationNumber(request.getRegistrationNumber());
        bus.setBusStatus(request.getBusStatus());

        return bus;
    }

    public BusResponse toResponse(Bus bus) {

        return new BusResponse(
                bus.getBusId(),
                bus.getOperatorId(),
                bus.getBusNumber(),
                bus.getBusType(),
                bus.getTotalSeats(),
                bus.getRegistrationNumber(),
                bus.getBusStatus()
        );
    }

    public void updateEntity(BusRequest request, Bus bus) {

        bus.setOperatorId(request.getOperatorId());
        bus.setBusNumber(request.getBusNumber());
        bus.setBusType(request.getBusType());
        bus.setTotalSeats(request.getTotalSeats());
        bus.setRegistrationNumber(request.getRegistrationNumber());
        bus.setBusStatus(request.getBusStatus());
    }
}
