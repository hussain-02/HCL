package com.busreservation.tripservice.dto.request;

import com.busreservation.tripservice.enums.BerthLevel;
import com.busreservation.tripservice.enums.SeatPosition;
import com.busreservation.tripservice.enums.SeatType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SeatRequest {

    @NotBlank(message = "Seat number is required")
    @Size(max = 20, message = "Seat number cannot exceed 20 characters")
    @Pattern(
            regexp = "^[A-Za-z0-9_-]+$",
            message = "Seat number can contain letters, numbers, hyphens and underscores"
    )
    private String seatNumber;

    @NotNull(message = "Seat type is required")
    private SeatType seatType;

    @NotNull(message = "Deck number is required")
    @Min(value = 1, message = "Deck number must be at least 1")
    private Integer deckNumber;

    @NotNull(message = "Row number is required")
    @Min(value = 1, message = "Row number must be at least 1")
    private Integer rowNumber;

    @NotNull(message = "Column number is required")
    @Min(value = 1, message = "Column number must be at least 1")
    private Integer columnNumber;

    @NotNull(message = "Berth level is required")
    private BerthLevel berthLevel;

    @NotNull(message = "Seat position is required")
    private SeatPosition seatPosition;
}
