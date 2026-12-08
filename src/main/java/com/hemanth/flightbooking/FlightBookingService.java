package com.hemanth.flightbooking;

import java.util.ArrayList;
import java.util.List;

public class FlightBookingService {
    private final List<Flight> flights = new ArrayList<>();
    private final List<Booking> bookings = new ArrayList<>();

    public void addFlight(Flight flight) {
        flights.add(flight);
    }

    public List<Flight> searchFlights(String from, String to) {
        return flights.stream()
                .filter(flight -> flight.getSource().equalsIgnoreCase(from.trim())
                        && flight.getDestination().equalsIgnoreCase(to.trim()))
                .toList();
    }

    public Booking bookFlight(String passenger, String number) {
        if (passenger == null || passenger.isBlank()) {
            throw new IllegalArgumentException("Passenger name is required.");
        }

        Flight flight = flights.stream()
                .filter(candidate -> candidate.getFlightNumber().equalsIgnoreCase(number.trim()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Flight not found."));

        flight.reserveSeat();
        Booking booking = new Booking(passenger.trim(), flight.getFlightNumber(), flight.getPrice());
        bookings.add(booking);
        return booking;
    }

    public List<Booking> getBookings() {
        return List.copyOf(bookings);
    }
}
