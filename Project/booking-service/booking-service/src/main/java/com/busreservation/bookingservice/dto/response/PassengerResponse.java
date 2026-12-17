package com.busreservation.bookingservice.dto.response;
import com.busreservation.bookingservice.enums.PassengerType;
import lombok.Builder;
import lombok.Getter;

import java.util.UUID;

@Getter
@Builder
public class PassengerResponse {

    private UUID passengerId;
    private String fullName;
    private Integer age;
    private PassengerType passengerType;
    private String gender;
}