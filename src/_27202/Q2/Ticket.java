package _27202.Q2;

import java.time.LocalDate;

public final class Ticket extends Payment {
    private String ticketNumber;
    private LocalDate issueDate;

    public Ticket(int id, LocalDate createdDate, LocalDate updatedDate, String airportName, String code, String location, String airlineName, String airlineCode, String contactEmail, String flightNumber, String departure, String destination, double baseFare, String pilotName, String licenseNumber, int experienceYears, String crewName, String role, String shift, String passengerName, int age, String gender, String contact, LocalDate bookingDate, String seatNumber, String travelClass, LocalDate paymentDate, String paymentMethod, double amountPaid, String ticketNumber, LocalDate issueDate) {
        super(id, createdDate, updatedDate, airportName, code, location, airlineName, airlineCode, contactEmail, flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears, crewName, role, shift, passengerName, age, gender, contact, bookingDate, seatNumber, travelClass, paymentDate, paymentMethod, amountPaid);
        this.ticketNumber = ticketNumber;
        this.issueDate = issueDate;
    }

    public String getTicketNumber() { return ticketNumber; }
    public void setTicketNumber(String ticketNumber) { this.ticketNumber = ticketNumber; }
    public LocalDate getIssueDate() { return issueDate; }
    public void setIssueDate(LocalDate issueDate) { this.issueDate = issueDate; }

    public double calculateFare() {
        double fare = getBaseFare();
        double taxes = fare * 0.15; // 15% taxes
        double discount = 0;
        
        // Class-based pricing
        if (getTravelClass().equals("Business")) fare *= 1.5;
        else if (getTravelClass().equals("First")) fare *= 2.0;
        
        // Age-based discount
        if (getAge() < 12) discount = fare * 0.1; // 10% child discount
        else if (getAge() >= 65) discount = fare * 0.05; // 5% senior discount
        
        return fare + taxes - discount;
    }

}