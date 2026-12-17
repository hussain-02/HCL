
package com.busreservation.tripservice.mapper;

import com.busreservation.tripservice.dto.request.SeatRequest;
import com.busreservation.tripservice.dto.response.SeatResponse;
import com.busreservation.tripservice.model.Bus;
import com.busreservation.tripservice.model.Seat;
import org.springframework.stereotype.Component;

@Component
public class SeatMapper {

    public Seat toEntity(SeatRequest request, Bus bus) {

        return Seat.builder()
                .bus(bus)
                .seatNumber(request.getSeatNumber().trim().toUpperCase())
                .seatType(request.getSeatType())
                .deckNumber(request.getDeckNumber())
                .rowNumber(request.getRowNumber())
                .columnNumber(request.getColumnNumber())
                .berthLevel(request.getBerthLevel())
                .seatPosition(request.getSeatPosition())
                .build();
    }

    public SeatResponse toResponse(Seat seat) {

        return SeatResponse.builder()
                .seatId(seat.getSeatId())
                .busId(seat.getBus().getBusId())
                .busNumber(seat.getBus().getBusNumber())
                .seatNumber(seat.getSeatNumber())
                .seatType(seat.getSeatType())
                .deckNumber(seat.getDeckNumber())
                .rowNumber(seat.getRowNumber())
                .columnNumber(seat.getColumnNumber())
                .berthLevel(seat.getBerthLevel())
                .seatPosition(seat.getSeatPosition())
                .build();
    }

    public void updateEntity(Seat seat, SeatRequest request) {

        seat.setSeatNumber(
                request.getSeatNumber().trim().toUpperCase()
        );

        seat.setSeatType(request.getSeatType());
        seat.setDeckNumber(request.getDeckNumber());
        seat.setRowNumber(request.getRowNumber());
        seat.setColumnNumber(request.getColumnNumber());
        seat.setBerthLevel(request.getBerthLevel());
        seat.setSeatPosition(request.getSeatPosition());
    }
}
