package com.busreservation.tripservice.dto.response;

import com.busreservation.tripservice.enums.BerthLevel;
import com.busreservation.tripservice.enums.SeatPosition;
import com.busreservation.tripservice.enums.SeatType;
import lombok.Builder;
import lombok.Getter;

import java.util.UUID;

@Getter
@Builder
public class SeatResponse {

    private UUID seatId;
    private UUID busId;
    private String busNumber;
    private String seatNumber;
    private SeatType seatType;
    private Integer deckNumber;
    private Integer rowNumber;
    private Integer columnNumber;
    private BerthLevel berthLevel;
    private SeatPosition seatPosition;
}
