package com.busreservation.bookingservice.model;

import com.busreservation.bookingservice.enums.SeatHoldStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "seat_holds")
@Getter
@Setter
@NoArgsConstructor
public class SeatHold {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "hold_id")
    private UUID holdId;

    @Column(name = "hold_group_id", nullable = false)
    private UUID holdGroupId;

    @Column(name = "trip_id", nullable = false)
    private UUID tripId;

    @Column(name = "seat_id", nullable = false)
    private UUID seatId;

    @Column(name = "seat_number", nullable = false)
    private String seatNumber;

    @Column(name = "boarding_trip_stop_id", nullable = false)
    private UUID boardingTripStopId;

    @Column(name = "dropping_trip_stop_id", nullable = false)
    private UUID droppingTripStopId;

    @Column(name = "boarding_stop_order", nullable = false)
    private Integer boardingStopOrder;

    @Column(name = "dropping_stop_order", nullable = false)
    private Integer droppingStopOrder;

    @Enumerated(EnumType.STRING)
    @Column(name = "hold_status", nullable = false)
    private SeatHoldStatus status;

    @Column(name = "expires_at", nullable = false)
    private Instant expiresAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = Instant.now();
    }
}
