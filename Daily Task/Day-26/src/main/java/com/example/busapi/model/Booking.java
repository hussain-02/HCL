package com.example.busapi.model;

public class Booking {

    private Long id;
    private String passengerName;
    private String source;
    private String destination;

    public Booking(Long id, String passengerName,
                   String source, String destination) {
        this.id = id;
        this.passengerName = passengerName;
        this.source = source;
        this.destination = destination;
    }

    public Long getId() {
        return id;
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

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }
}