package com.busreservation.tripservice.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "buses")
public class Bus {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "bus_id")
    private UUID busId;

    // Reference to Auth Service
    @Column(name = "operator_id", nullable = false)
    private Long operatorId;

    @Column(name = "bus_number",
            nullable = false, unique = true, length = 30)
    private String busNumber;

    @Column(name = "bus_type", nullable = false, length = 30)
    private String busType;

    @Column(name = "total_seats", nullable = false)
    private Integer totalSeats;

    @Column(name = "registration_number",
            unique = true, length = 50)
    private String registrationNumber;

    @Column(name = "bus_status", nullable = false, length = 20)
    private String busStatus = "ACTIVE";

    @PrePersist
    public void prePersist() {
        if (busStatus == null || busStatus.isBlank()) {
            busStatus = "ACTIVE";
        }
    }
}
