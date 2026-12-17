package com.example.busapi.dto.response;

public class BookingResponse {

    private Long bookingId;
    private String passengerName;
    private String source;
    private String destination;

    public BookingResponse(Long bookingId,
                           String passengerName,
                           String source,
                           String destination) {
        this.bookingId = bookingId;
        this.passengerName = passengerName;
        this.source = source;
        this.destination = destination;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }
}