
package com.busreservation.tripservice.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(
        name = "route_stops",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_route_stop",
                        columnNames = {"route_id", "stop_id"}
                ),
                @UniqueConstraint(
                        name = "uk_route_stop_order",
                        columnNames = {"route_id", "stop_order"}
                )
        },
        indexes = {
                @Index(name = "idx_route_stop_route_id", columnList = "route_id"),
                @Index(name = "idx_route_stop_stop_id", columnList = "stop_id")
        }
)
public class RouteStop {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "route_stop_id")
    private UUID routeStopId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "route_id", nullable = false)
    private Route route;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "stop_id", nullable = false)
    private Stop stop;

    @Column(name = "stop_order", nullable = false)
    private Integer stopOrder;

    @Column(name = "distance_from_origin", precision = 8, scale = 2)
    private BigDecimal distanceFromOrigin;
}
