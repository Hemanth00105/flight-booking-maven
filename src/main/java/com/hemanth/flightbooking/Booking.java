package com.hemanth.flightbooking;

import java.math.BigDecimal;
import java.util.UUID;

public class Booking {
    private final String bookingId = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    private final String passengerName;
    private final String flightNumber;
    private final BigDecimal amount;

    public Booking(String passengerName, String flightNumber, BigDecimal amount) {
        this.passengerName = passengerName;
        this.flightNumber = flightNumber;
        this.amount = amount;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return "Booking ID: " + bookingId
                + "\nPassenger: " + passengerName
                + "\nFlight: " + flightNumber
                + "\nAmount: Rs." + amount;
    }
}
