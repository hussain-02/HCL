package com.busreservation.tripservice.dto.request;

import jakarta.validation.constraints.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BusRequest {

    @NotNull(message = "Operator ID is required")
    @Positive(message = "Operator ID must be positive")
    private Long operatorId;

    @NotBlank(message = "Bus number is required")
    @Size(max = 30, message = "Bus number cannot exceed 30 characters")
    private String busNumber;

    @NotBlank(message = "Bus type is required")
    @Size(max = 30, message = "Bus type cannot exceed 30 characters")
    private String busType;

    @NotNull(message = "Total seats is required")
    @Positive(message = "Total seats must be greater than zero")
    private Integer totalSeats;

    @Size(max = 50, message = "Registration number cannot exceed 50 characters")
    private String registrationNumber;

    @NotBlank(message = "Bus status is required")
    private String busStatus;
}
