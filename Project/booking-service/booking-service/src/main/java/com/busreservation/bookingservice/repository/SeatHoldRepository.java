package com.busreservation.bookingservice.repository;

import com.busreservation.bookingservice.model.SeatHold;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface SeatHoldRepository extends JpaRepository<SeatHold, UUID> {

    @Query(value = """
            SELECT EXISTS (
                SELECT 1
                FROM seat_holds h
                WHERE h.trip_id = :tripId
                  AND h.seat_id = :seatId
                  AND h.boarding_stop_order < :droppingOrder
                  AND h.dropping_stop_order > :boardingOrder
                  AND (
                      h.hold_status = 'CONFIRMED'
                      OR (
                          h.hold_status = 'ACTIVE'
                          AND h.expires_at > :now
                      )
                  )
            )
            """, nativeQuery = true)
    boolean existsConflictingHold(@Param("tripId") UUID tripId, @Param("seatId") UUID seatId, @Param("boardingOrder") Integer boardingOrder, @Param("droppingOrder") Integer droppingOrder, @Param("now") Instant now);

    List<SeatHold> findAllByHoldGroupIdOrderBySeatNumber(UUID holdGroupId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
            SELECT hold
            FROM SeatHold hold
            WHERE hold.holdGroupId = :holdGroupId
            ORDER BY hold.seatId
            """)
    List<SeatHold> findAndLockByHoldGroupId(@Param("holdGroupId") UUID holdGroupId);


    @Modifying(
            clearAutomatically = true,
            flushAutomatically = true
    )
    @Query(value = """
    UPDATE seat_holds
    SET hold_status = 'EXPIRED'
    WHERE hold_status = 'ACTIVE'
    AND expires_at <= :now
    """, nativeQuery = true)
    int expireOldHolds(@Param("now") Instant now);



    @Query(value = """
        SELECT COUNT(*)
        FROM seat_holds h
        WHERE h.trip_id = :tripId
          AND h.seat_id = :seatId
          AND h.boarding_stop_order < :droppingStopOrder
          AND h.dropping_stop_order > :boardingStopOrder
          AND (
              h.hold_status = 'CONFIRMED'
              OR (
                  h.hold_status = 'ACTIVE'
                  AND h.expires_at > :now
              )
          )
        """, nativeQuery = true)
    long countConflictingHolds(
            @Param("tripId") UUID tripId,
            @Param("seatId") UUID seatId,
            @Param("boardingStopOrder") Integer boardingStopOrder,
            @Param("droppingStopOrder") Integer droppingStopOrder,
            @Param("now") Instant now
    );
}
