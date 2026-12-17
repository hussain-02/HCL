package com.busreservation.bookingservice.dto.request;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;
import java.util.UUID;

public record SeatHoldRequest(

        @NotNull
        UUID tripId,

        @NotNull
        UUID boardingTripStopId,

        @NotNull
        UUID droppingTripStopId,

        @NotEmpty
        @Size(max = 6)
        List<UUID> seatIds

) {
}