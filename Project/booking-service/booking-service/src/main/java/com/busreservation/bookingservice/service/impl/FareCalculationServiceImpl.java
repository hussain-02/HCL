package com.busreservation.bookingservice.service.impl;

import com.busreservation.bookingservice.config.TripServiceClient;
import com.busreservation.bookingservice.dto.response.SegmentFareResponse;
import com.busreservation.bookingservice.exception.BusinessException;
import com.busreservation.bookingservice.service.FareCalculationService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class FareCalculationServiceImpl
        implements FareCalculationService {

    private final TripServiceClient tripServiceClient;

    @Override
    public SegmentFareResponse calculateFare(
            UUID tripId,
            UUID boardingTripStopId,
            UUID droppingTripStopId) {

        log.info("FareCalculationServiceImpl :: calculateFare :: Init");

        SegmentFareResponse response =
                tripServiceClient.calculateSegmentFare(
                        tripId,
                        boardingTripStopId,
                        droppingTripStopId
                );

        if (response == null
                || response.baseFare() == null
                || response.segmentFare() == null
                || response.segmentDistance() == null
                || response.totalRouteDistance() == null) {

            throw new BusinessException(
                    "Fare information is unavailable"
            );
        }

        if (response.totalRouteDistance().compareTo(BigDecimal.ZERO) <= 0
                || response.segmentDistance().compareTo(BigDecimal.ZERO) <= 0
                || response.segmentDistance()
                .compareTo(response.totalRouteDistance()) > 0
                || response.segmentFare().compareTo(BigDecimal.ZERO) < 0) {

            throw new BusinessException(
                    "Invalid fare or route distance returned by Trip Service"
            );
        }

        log.info("FareCalculationServiceImpl :: calculateFare :: Ends");

        return response;
    }
}