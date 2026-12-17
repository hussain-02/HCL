package com.busreservation.tripservice.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
        name = "trip_stops",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_trip_stop_order",
                        columnNames = {"trip_id", "stop_order"}
                ),
                @UniqueConstraint(
                        name = "uk_trip_stop",
                        columnNames = {"trip_id", "stop_id"}
                )
        },
        indexes = {
                @Index(name = "idx_trip_stop_trip_id", columnList = "trip_id")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TripStop {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "trip_stop_id", nullable = false, updatable = false)
    private UUID tripStopId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "trip_id", nullable = false)
    private Trip trip;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "stop_id", nullable = false)
    private Stop stop;

    @Column(name = "stop_order", nullable = false)
    private Integer stopOrder;

    @Column(name = "arrival_time")
    private Instant arrivalTime;

    @Column(name = "departure_time")
    private Instant departureTime;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    public void onCreate() {
        this.createdAt = Instant.now();
    }
}
