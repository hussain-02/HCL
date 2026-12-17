package com.busreservation.bookingservice.model;

import com.busreservation.bookingservice.enums.BookingStatus;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Table(name = "bookings",
        indexes = {
                @Index(name = "idx_booking_trip_id", columnList = "trip_id"),
                @Index(name = "idx_booking_status", columnList = "booking_status"),
                @Index(name = "idx_booking_created_at", columnList = "created_at")
        },
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_booking_pnr", columnNames = "pnr"),
                @UniqueConstraint(name = "uk_booking_hold_group", columnNames = "hold_group_id")
        })
public class Booking {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "booking_id", updatable = false, nullable = false)
    private UUID bookingId;

    @Column(name = "pnr", nullable = false, unique = true, length = 12)
    private String pnr;

    @Column(name = "hold_group_id", unique = true)
    private UUID holdGroupId;

    @Column(name = "trip_id", nullable = false)
    private UUID tripId;

    @Column(name = "boarding_trip_stop_id", nullable = false)
    private UUID boardingTripStopId;

    @Column(name = "dropping_trip_stop_id", nullable = false)
    private UUID droppingTripStopId;

    @Enumerated(EnumType.STRING)
    @Column(name = "booking_status", nullable = false, length = 20)
    private BookingStatus bookingStatus;

    @Column(name = "total_fare", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalFare;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at")
    private Instant updatedAt;

    @OneToMany(mappedBy = "booking", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Passenger> passengers = new ArrayList<>();

    @OneToMany(mappedBy = "booking", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BookingSeat> bookingSeats = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        Instant now = Instant.now();
        if (createdAt == null) createdAt = now;
        if (bookingStatus == null) bookingStatus = BookingStatus.INITIATED;
        if (totalFare == null) totalFare = BigDecimal.ZERO;
    }

    @PreUpdate
    protected void onUpdate() { updatedAt = Instant.now(); }

    public void addPassenger(Passenger passenger) {
        passengers.add(passenger);
        passenger.setBooking(this);
    }

    public void addBookingSeat(BookingSeat bookingSeat) {
        bookingSeats.add(bookingSeat);
        bookingSeat.setBooking(this);
    }
}
