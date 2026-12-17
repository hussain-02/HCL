package com.busreservation.tripservice.model;
import com.busreservation.tripservice.enums.BerthLevel;
import com.busreservation.tripservice.enums.SeatPosition;
import com.busreservation.tripservice.enums.SeatType;
import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Entity
@Table(
        name = "seats",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_bus_seat_number",
                        columnNames = {"bus_id", "seat_number"}
                ),
                @UniqueConstraint(
                        name = "uk_bus_seat_position",
                        columnNames = {
                                "bus_id",
                                "deck_number",
                                "seat_row",
                                "column_number"
                        }
                )
        },
        indexes = {
                @Index(
                        name = "idx_seat_bus_id",
                        columnList = "bus_id"
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "seat_id", updatable = false, nullable = false)
    private UUID seatId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "bus_id", nullable = false)
    private Bus bus;

    @Column(name = "seat_number", nullable = false, length = 20)
    private String seatNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "seat_type", nullable = false, length = 30)
    private SeatType seatType;

    @Column(name = "deck_number", nullable = false)
    private Integer deckNumber;

    @Column(name = "seat_row", nullable = false)
    private Integer rowNumber;

    @Column(name = "column_number", nullable = false)
    private Integer columnNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "berth_level", nullable = false, length = 30)
    private BerthLevel berthLevel;

    @Enumerated(EnumType.STRING)
    @Column(name = "seat_position", nullable = false, length = 30)
    private SeatPosition seatPosition;
}
