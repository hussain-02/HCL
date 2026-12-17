package com.busreservation.tripservice.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StopResponse{

    private UUID stopId;
    private String stopName;
    private String city;
    private String state;
    private Double latitude;
    private Double longitude;

}

