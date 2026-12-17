package com.busreservation.bookingservice.model;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
        name = "trip_seat_inventory",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_trip_seat",
                        columnNames = {"trip_id", "seat_id"}
                )
        }

)
@Getter
@Setter
@NoArgsConstructor
public class TripSeatInventory {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "inventory_id")
    private UUID inventoryId;

    @Column(name = "trip_id", nullable = false)
    private UUID tripId;

    @Column(name = "bus_id", nullable = false)
    private UUID busId;

    @Column(name = "seat_id", nullable = false)
    private UUID seatId;

    @Column(name = "seat_number", nullable = false)
    private String seatNumber;

    @Column(name = "seat_type")
    private String seatType;

    @Column(name = "seat_position")
    private String seatPosition;

    @Column(name = "berth_level")
    private String berthLevel;

    @Column(name = "deck_number")
    private Integer deckNumber;


    @Column(name = "seat_row")
    private Integer rowNumber;

    @Column(name = "column_number")
    private Integer columnNumber;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = Instant.now();
    }
}
