package com.busreservation.bookingservice.model;

import com.busreservation.bookingservice.enums.SeatAllocationStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(
        name = "booking_seats",
        indexes = {
                @Index(name = "idx_booking_seat_booking_id", columnList = "booking_id"),
                @Index(name = "idx_booking_seat_seat_id", columnList = "seat_id")
        },
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_booking_seat_passenger",
                        columnNames = "passenger_id"
                )
        }
)
public class BookingSeat {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "booking_seat_id", updatable = false, nullable = false)
    private UUID bookingSeatId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "booking_id", nullable = false)
    private Booking booking;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "passenger_id", nullable = false)
    private Passenger passenger;

    @Column(name = "seat_id", nullable = false)
    private UUID seatId;

    @Column(name = "seat_number", nullable = false, length = 20)
    private String seatNumber;

    @Column(name = "fare", nullable = false, precision = 10, scale = 2)
    private BigDecimal fare;

    @Enumerated(EnumType.STRING)
    @Column(name = "allocation_status", nullable = false, length = 20)
    private SeatAllocationStatus allocationStatus;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = Instant.now();
        }

        if (allocationStatus == null) {
            allocationStatus = SeatAllocationStatus.ALLOCATED;
        }
    }
}
