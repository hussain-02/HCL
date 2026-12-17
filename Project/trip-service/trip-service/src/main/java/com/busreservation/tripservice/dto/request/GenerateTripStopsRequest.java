package com.busreservation.tripservice.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public record GenerateTripStopsRequest(

        @NotEmpty(message = "Trip stop schedule cannot be empty")
        List<@Valid TripStopScheduleItem> stops

) {}
