package com.busreservation.bookingservice.repository;

import com.busreservation.bookingservice.model.TripSeatInventory;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface TripSeatInventoryRepository extends JpaRepository<TripSeatInventory, UUID> {

    List<TripSeatInventory> findAllByTripIdOrderBySeatNumber(UUID tripId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
            SELECT inventory
            FROM TripSeatInventory inventory
            WHERE inventory.tripId = :tripId
              AND inventory.seatId IN :seatIds
            ORDER BY inventory.seatId
            """)
    List<TripSeatInventory> findAndLockSeats(@Param("tripId") UUID tripId, @Param("seatIds") List<UUID> seatIds);


    @Modifying
    @Query(value = """
    INSERT IGNORE INTO trip_seat_inventory (
        inventory_id,
        trip_id,
        bus_id,
        seat_id,
        seat_number,
        seat_type,
        seat_position,
        berth_level,
        deck_number,
        seat_row,
        column_number,
        created_at
    )
    VALUES (
        :inventoryId,
        :tripId,
        :busId,
        :seatId,
        :seatNumber,
        :seatType,
        :seatPosition,
        :berthLevel,
        :deckNumber,
        :rowNumber,
        :columnNumber,
        CURRENT_TIMESTAMP
    )
    """, nativeQuery = true)
    int insertIfAbsent(
            @Param("inventoryId") UUID inventoryId,
            @Param("tripId") UUID tripId,
            @Param("busId") UUID busId,
            @Param("seatId") UUID seatId,
            @Param("seatNumber") String seatNumber,
            @Param("seatType") String seatType,
            @Param("seatPosition") String seatPosition,
            @Param("berthLevel") String berthLevel,
            @Param("deckNumber") Integer deckNumber,
            @Param("rowNumber") Integer rowNumber,
            @Param("columnNumber") Integer columnNumber
    );

}