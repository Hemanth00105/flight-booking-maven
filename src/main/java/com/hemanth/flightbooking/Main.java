package com.hemanth.flightbooking;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        FlightBookingService service = new FlightBookingService();
        loadFlights(service);

        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("===== FLIGHT BOOKING SYSTEM (DEMO) =====");
            System.out.print("Source city: ");
            String from = sc.nextLine();

            System.out.print("Destination city: ");
            String to = sc.nextLine();

            List<Flight> found = service.searchFlights(from, to);
            if (found.isEmpty()) {
                System.out.println("No flights found.");
                return;
            }

            System.out.println("\nAvailable flights:");
            found.forEach(System.out::println);

            System.out.print("\nFlight number to book: ");
            String number = sc.nextLine();

            System.out.print("Passenger name: ");
            String name = sc.nextLine();

            try {
                Booking booking = service.bookFlight(name, number);
                System.out.println("\nBOOKING CONFIRMED (DEMO)\n" + booking);
                System.out.println("This learning project does not issue real tickets or process payments.");
            } catch (RuntimeException e) {
                System.out.println("Booking failed: " + e.getMessage());
            }
        }
    }

    private static void loadFlights(FlightBookingService service) {
        service.addFlight(new Flight("AI101", "Air India", "Hyderabad", "Delhi",
                "09:00", new BigDecimal("5500.00"), 12));
        service.addFlight(new Flight("6E202", "IndiGo", "Hyderabad", "Mumbai",
                "12:30", new BigDecimal("4200.00"), 8));
        service.addFlight(new Flight("UK303", "Vistara", "Delhi", "Hyderabad",
                "18:15", new BigDecimal("5100.00"), 10));
    }
}
