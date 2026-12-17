package com.busreservation.bookingservice.mapper;


import com.busreservation.bookingservice.dto.request.BookingCreateRequest;
import com.busreservation.bookingservice.dto.request.PassengerRequest;
import com.busreservation.bookingservice.dto.response.BookingResponse;
import com.busreservation.bookingservice.dto.response.PassengerResponse;
import com.busreservation.bookingservice.model.Booking;
import com.busreservation.bookingservice.model.Passenger;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class BookingMapper {

    public Booking toEntity(BookingCreateRequest request) {

        Booking booking = new Booking();

        booking.setTripId(request.getTripId());
        booking.setBoardingTripStopId(request.getBoardingTripStopId());
        booking.setDroppingTripStopId(request.getDroppingTripStopId());
        booking.setTotalFare(BigDecimal.ZERO);

        request.getPassengers().forEach(passengerRequest -> {
            Passenger passenger = toPassengerEntity(passengerRequest);
            booking.addPassenger(passenger);
        });

        return booking;
    }

    public Passenger toPassengerEntity(PassengerRequest request) {

        Passenger passenger = new Passenger();

        passenger.setFullName(request.getFullName().trim());
        passenger.setAge(request.getAge());
        passenger.setPassengerType(request.getPassengerType());
        passenger.setGender(request.getGender().trim());

        return passenger;
    }

    public BookingResponse toResponse(Booking booking) {

        List<PassengerResponse> passengerResponses = booking.getPassengers().stream().map(this::toPassengerResponse).toList();

        return BookingResponse.builder().bookingId(booking.getBookingId()).pnr(booking.getPnr()).tripId(booking.getTripId()).boardingTripStopId(booking.getBoardingTripStopId()).droppingTripStopId(booking.getDroppingTripStopId()).bookingStatus(booking.getBookingStatus()).totalFare(booking.getTotalFare()).createdAt(booking.getCreatedAt()).passengers(passengerResponses).build();
    }

    private PassengerResponse toPassengerResponse(Passenger passenger) {

        return PassengerResponse.builder().passengerId(passenger.getPassengerId()).fullName(passenger.getFullName()).age(passenger.getAge()).passengerType(passenger.getPassengerType()).gender(passenger.getGender()).build();
    }
}
