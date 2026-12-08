package com.hemanth.flightbooking;

import java.math.BigDecimal;

public class Flight {
    private final String flightNumber;
    private final String airline;
    private final String source;
    private final String destination;
    private final String departureTime;
    private final BigDecimal price;
    private int availableSeats;

    public Flight(String flightNumber, String airline, String source, String destination,
                  String departureTime, BigDecimal price, int availableSeats) {
        this.flightNumber = flightNumber;
        this.airline = airline;
        this.source = source;
        this.destination = destination;
        this.departureTime = departureTime;
        this.price = price;
        this.availableSeats = availableSeats;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getAirline() {
        return airline;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void reserveSeat() {
        if (availableSeats <= 0) {
            throw new IllegalStateException("No seats available.");
        }
        availableSeats--;
    }

    @Override
    public String toString() {
        return flightNumber + " | " + airline + " | " + source + " -> " + destination
                + " | " + departureTime + " | Rs." + price + " | Seats: " + availableSeats;
    }
}
