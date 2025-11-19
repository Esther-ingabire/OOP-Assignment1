package _27202.Q2;

import java.time.LocalDate;

public class Flight extends Airline {
    private String flightNumber;
    private String departure;
    private String destination;
    private double baseFare;

    public Flight(int id, LocalDate createdDate, LocalDate updatedDate, String airportName, String code, String location, String airlineName, String airlineCode, String contactEmail, String flightNumber, String departure, String destination, double baseFare) {
        super(id, createdDate, updatedDate, airportName, code, location, airlineName, airlineCode, contactEmail);
        if (baseFare <= 0) throw new IllegalArgumentException("Base fare must be > 0");
        if (departure == null || departure.trim().isEmpty()) throw new IllegalArgumentException("Departure cannot be empty");
        if (destination == null || destination.trim().isEmpty()) throw new IllegalArgumentException("Destination cannot be empty");
        this.flightNumber = flightNumber;
        this.departure = departure;
        this.destination = destination;
        this.baseFare = baseFare;
    }

    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }
    public String getDeparture() { return departure; }
    public void setDeparture(String departure) { 
        if (departure == null || departure.trim().isEmpty()) throw new IllegalArgumentException("Departure cannot be empty");
        this.departure = departure; 
    }
    public String getDestination() { return destination; }
    public void setDestination(String destination) { 
        if (destination == null || destination.trim().isEmpty()) throw new IllegalArgumentException("Destination cannot be empty");
        this.destination = destination; 
    }
    public double getBaseFare() { return baseFare; }
    public void setBaseFare(double baseFare) { 
        if (baseFare <= 0) throw new IllegalArgumentException("Base fare must be > 0");
        this.baseFare = baseFare; 
    }
}