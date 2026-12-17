package com.busreservation.bookingservice.dto.request;


import com.busreservation.bookingservice.enums.PassengerType;
import jakarta.validation.constraints.*;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PassengerRequest {

    @NotBlank(message = "Passenger name is required")
    @Size(max = 100, message = "Passenger name cannot exceed 100 characters")
    private String fullName;

    @NotNull(message = "Passenger age is required")
    @Min(value = 0, message = "Age cannot be negative")
    @Max(value = 120, message = "Age cannot exceed 120")
    private Integer age;

    @NotNull(message = "Passenger type is required")
    private PassengerType passengerType;

    @NotBlank(message = "Gender is required")
    @Size(max = 20, message = "Gender cannot exceed 20 characters")
    private String gender;
}

