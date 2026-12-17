package com.busreservation.bookingservice.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.util.List;
import java.util.UUID;

public record BookingConfirmationRequest(

        @NotNull(message = "Hold group ID is required")
        UUID holdGroupId,

        @NotEmpty(message = "At least one passenger is required")
        @Size(max = 6, message = "Maximum six passengers are allowed")
        List<@Valid PassengerRequest> passengers

) {
}