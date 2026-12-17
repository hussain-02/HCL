package com.busreservation.bookingservice.config;

import com.busreservation.bookingservice.dto.response.SegmentFareResponse;
import com.busreservation.bookingservice.dto.response.TripResponse;
import com.busreservation.bookingservice.dto.response.TripStopResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.UUID;

import com.busreservation.bookingservice.client.dto.BusSeatResponse;
import org.springframework.web.bind.annotation.RequestParam;


@FeignClient(name = "trip-service", url = "${services.trip-service.url}")
public interface TripServiceClient {

    @GetMapping("/api/v1/trip/trips/{tripId}")
    TripResponse getTripById(@PathVariable("tripId") UUID tripId);

    @GetMapping("/api/v1/trip/trip-stops/{tripId}/stops")
    List<TripStopResponse> getTripStopsByTripId(@PathVariable("tripId") UUID tripId);

    @GetMapping("/api/v1/trip/seats/buses/{busId}/seats")
    List<BusSeatResponse> getSeatsByBusId(@PathVariable("busId") UUID busId);


    @GetMapping("/api/v1/trip/trips/{tripId}/segment-fare")
    SegmentFareResponse calculateSegmentFare(@PathVariable("tripId") UUID tripId, @RequestParam("boardingTripStopId") UUID boardingTripStopId, @RequestParam("droppingTripStopId") UUID droppingTripStopId);
}