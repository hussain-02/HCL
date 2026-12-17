package com.busreservation.tripservice.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BusResponse {

    private UUID busId;
    private Long operatorId;
    private String busNumber;
    private String busType;
    private Integer totalSeats;
    private String registrationNumber;
    private String busStatus;
}
