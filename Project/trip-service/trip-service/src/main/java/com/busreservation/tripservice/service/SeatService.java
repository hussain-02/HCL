
package com.busreservation.tripservice.service;

import com.busreservation.tripservice.dto.request.SeatRequest;
import com.busreservation.tripservice.dto.response.SeatResponse;

import java.util.List;
import java.util.UUID;

public interface SeatService {

    SeatResponse createSeat(UUID busId, SeatRequest request);

    List<SeatResponse> getSeatsByBusId(UUID busId);

    SeatResponse getSeatById(UUID seatId);

    SeatResponse updateSeat(UUID seatId, SeatRequest request);

    void deleteSeat(UUID seatId);
}
