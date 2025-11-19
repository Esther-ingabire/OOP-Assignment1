package _27202.Q2;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("27202 - Airline Booking System - Enter All Data:");

        // Entity data
        int id = 0;
        do {
            System.out.print("Enter ID (must be > 0): ");
            try {
                id = scanner.nextInt();
                if (id <= 0)
                    System.out.println("27202 - Error: ID must be > 0");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                id = 0;
            }
        } while (id <= 0);
        scanner.nextLine();

        LocalDate createdDate = null;
        do {
            System.out.print("Enter created date (YYYY-MM-DD): ");
            try {
                String createdDateStr = scanner.nextLine();
                createdDate = LocalDate.parse(createdDateStr);
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter date in YYYY-MM-DD format");
                createdDate = null;
            }
        } while (createdDate == null);

        LocalDate updatedDate = null;
        do {
            System.out.print("Enter updated date (YYYY-MM-DD): ");
            try {
                String updatedDateStr = scanner.nextLine();
                updatedDate = LocalDate.parse(updatedDateStr);
                if (updatedDate.isBefore(createdDate)) {
                    System.out.println("27202 - Error: Updated date cannot be before created date");
                    updatedDate = null;
                }
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter date in YYYY-MM-DD format");
                updatedDate = null;
            }
        } while (updatedDate == null);

        // Airport data
        System.out.print("Enter airport name: ");
        String airportName = scanner.nextLine();
        System.out.print("Enter location: ");
        String location = scanner.nextLine();

        String code;
        do {
            System.out.print("Enter airport code (3 uppercase letters): ");
            code = scanner.nextLine();
            if (!code.matches("[A-Z]{3}"))
                System.out.println("27202 - Error: Code must be 3 uppercase letters");
        } while (!code.matches("[A-Z]{3}"));

        // Airline data
        System.out.print("Enter airline name: ");
        String airlineName = scanner.nextLine();

        String airlineCode;
        do {
            System.out.print("Enter airline code (2-4 letters): ");
            airlineCode = scanner.nextLine();
            if (!airlineCode.matches("[A-Za-z]{2,4}"))
                System.out.println("27202 - Error: Airline code must be 2-4 letters");
        } while (!airlineCode.matches("[A-Za-z]{2,4}"));

        String contactEmail;
        do {
            System.out.print("Enter contact email: ");
            contactEmail = scanner.nextLine();
            if (!contactEmail.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"))
                System.out.println("27202 - Error: Invalid email format");
        } while (!contactEmail.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"));

        // Flight data
        String flightNumber;
        do {
            System.out.print("Enter flight number (cannot be empty): ");
            flightNumber = scanner.nextLine();
            if (flightNumber == null || flightNumber.trim().isEmpty())
                System.out.println("27202 - Error: Flight number cannot be empty");
        } while (flightNumber == null || flightNumber.trim().isEmpty());

        String departure;
        do {
            System.out.print("Enter departure (cannot be empty): ");
            departure = scanner.nextLine();
            if (departure == null || departure.trim().isEmpty())
                System.out.println("27202 - Error: Departure cannot be empty");
        } while (departure == null || departure.trim().isEmpty());

        String destination;
        do {
            System.out.print("Enter destination (cannot be empty): ");
            destination = scanner.nextLine();
            if (destination == null || destination.trim().isEmpty())
                System.out.println("27202 - Error: Destination cannot be empty");
        } while (destination == null || destination.trim().isEmpty());

        double baseFare = 0;
        do {
            System.out.print("Enter base fare (must be > 0): ");
            try {
                baseFare = scanner.nextDouble();
                if (baseFare <= 0)
                    System.out.println("27202 - Error: Base fare must be > 0");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                baseFare = 0;
            }
        } while (baseFare <= 0);
        scanner.nextLine();

        // Pilot data
        System.out.print("Enter pilot name: ");
        String pilotName = scanner.nextLine();

        String licenseNumber;
        do {
            System.out.print("Enter license number (cannot be empty): ");
            licenseNumber = scanner.nextLine();
            if (licenseNumber == null || licenseNumber.trim().isEmpty())
                System.out.println("27202 - Error: License number cannot be empty");
        } while (licenseNumber == null || licenseNumber.trim().isEmpty());

        int experienceYears = 0;
        do {
            System.out.print("Enter experience years (must be >= 2): ");
            try {
                experienceYears = scanner.nextInt();
                if (experienceYears < 2)
                    System.out.println("27202 - Error: Experience years must be >= 2");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                experienceYears = 0;
            }
        } while (experienceYears < 2);
        scanner.nextLine();

        // CabinCrew data
        System.out.print("Enter crew name: ");
        String crewName = scanner.nextLine();

        String role;
        do {
            System.out.print("Enter role (cannot be empty): ");
            role = scanner.nextLine();
            if (role == null || role.trim().isEmpty())
                System.out.println("27202 - Error: Role cannot be empty");
        } while (role == null || role.trim().isEmpty());

        String shift;
        do {
            System.out.print("Enter shift (Day/Night): ");
            shift = scanner.nextLine();
            if (!shift.equals("Day") && !shift.equals("Night"))
                System.out.println("27202 - Error: Shift must be Day or Night");
        } while (!shift.equals("Day") && !shift.equals("Night"));

        // Passenger data
        System.out.print("Enter passenger name: ");
        String passengerName = scanner.nextLine();

        int age = 0;
        do {
            System.out.print("Enter age (must be > 0): ");
            try {
                age = scanner.nextInt();
                if (age <= 0)
                    System.out.println("27202 - Error: Age must be > 0");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                age = 0;
            }
        } while (age <= 0);
        scanner.nextLine();

        String gender;
        do {
            System.out.print("Enter gender (Male/Female/Other): ");
            gender = scanner.nextLine();
            if (!gender.equals("Male") && !gender.equals("Female") && !gender.equals("Other"))
                System.out.println("27202 - Error: Gender must be Male, Female, or Other");
        } while (!gender.equals("Male") && !gender.equals("Female") && !gender.equals("Other"));

        String contact;
        do {
            System.out.print("Enter contact (exactly 10 digits): ");
            contact = scanner.nextLine();
            if (!contact.matches("\\d{10}"))
                System.out.println("27202 - Error: Contact must be exactly 10 digits");
        } while (!contact.matches("\\d{10}"));

        // Booking data
        LocalDate bookingDate = null;
        do {
            System.out.print("Enter booking date (YYYY-MM-DD): ");
            try {
                String bookingDateStr = scanner.nextLine();
                bookingDate = LocalDate.parse(bookingDateStr);
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter date in YYYY-MM-DD format");
                bookingDate = null;
            }
        } while (bookingDate == null);

        System.out.print("Enter seat number: ");
        String seatNumber = scanner.nextLine();

        String travelClass;
        do {
            System.out.print("Enter travel class (Economy/Business/First): ");
            travelClass = scanner.nextLine();
            if (!travelClass.equals("Economy") && !travelClass.equals("Business") && !travelClass.equals("First"))
                System.out.println("27202 - Error: Travel class must be Economy, Business, or First");
        } while (!travelClass.equals("Economy") && !travelClass.equals("Business") && !travelClass.equals("First"));

        // Payment data
        LocalDate paymentDate = null;
        do {
            System.out.print("Enter payment date (YYYY-MM-DD): ");
            try {
                String paymentDateStr = scanner.nextLine();
                paymentDate = LocalDate.parse(paymentDateStr);
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter date in YYYY-MM-DD format");
                paymentDate = null;
            }
        } while (paymentDate == null);

        String paymentMethod;
        do {
            System.out.print("Enter payment method (cannot be empty): ");
            paymentMethod = scanner.nextLine();
            if (paymentMethod == null || paymentMethod.trim().isEmpty())
                System.out.println("27202 - Error: Payment method cannot be empty");
        } while (paymentMethod == null || paymentMethod.trim().isEmpty());

        double amountPaid = 0;
        do {
            System.out.print("Enter amount paid (must be > 0): ");
            try {
                amountPaid = scanner.nextDouble();
                if (amountPaid <= 0)
                    System.out.println("27202 - Error: Amount paid must be > 0");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                amountPaid = 0;
            }
        } while (amountPaid <= 0);
        scanner.nextLine();

        // Ticket data
        System.out.print("Enter ticket number: ");
        String ticketNumber = scanner.nextLine();

        LocalDate issueDate = null;
        do {
            System.out.print("Enter issue date (YYYY-MM-DD): ");
            try {
                String issueDateStr = scanner.nextLine();
                issueDate = LocalDate.parse(issueDateStr);
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter date in YYYY-MM-DD format");
                issueDate = null;
            }
        } while (issueDate == null);

        Ticket ticket = new Ticket(id, createdDate, updatedDate, airportName, code, location, airlineName, airlineCode,
                contactEmail, flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears,
                crewName, role, shift, passengerName, age, gender, contact, bookingDate, seatNumber, travelClass,
                paymentDate, paymentMethod, amountPaid, ticketNumber, issueDate);

        // Display ALL inserted data
        System.out.println("\n27202 - ALL INSERTED DATA:");
        System.out.println("27202 - Entity: ID=" + id + ", Created=" + createdDate + ", Updated=" + updatedDate);
        System.out.println("27202 - Airport: " + airportName + ", Code=" + code + ", Location=" + location);
        System.out.println("27202 - Airline: " + airlineName + ", Code=" + airlineCode + ", Email=" + contactEmail);
        System.out.println(
                "27202 - Flight: " + flightNumber + ", " + departure + "→" + destination + ", Fare=$" + baseFare);
        System.out.println("27202 - Pilot: " + pilotName + ", License=" + licenseNumber + ", Experience="
                + experienceYears + "yrs");
        System.out.println("27202 - Crew: " + crewName + ", Role=" + role + ", Shift=" + shift);
        System.out.println(
                "27202 - Passenger: " + passengerName + ", Age=" + age + ", Gender=" + gender + ", Contact=" + contact);
        System.out.println("27202 - Booking: Date=" + bookingDate + ", Seat=" + seatNumber + ", Class=" + travelClass);
        System.out.println(
                "27202 - Payment: Date=" + paymentDate + ", Method=" + paymentMethod + ", Amount=$" + amountPaid);
        System.out.println("27202 - Ticket: Number=" + ticketNumber + ", Issue=" + issueDate);

        double finalFare = ticket.calculateFare();
        System.out.println("\n27202 - AIRLINE TICKET");
        System.out.println("27202 - Ticket Number: " + ticketNumber);
        System.out.println("27202 - Issue Date: " + issueDate);
        System.out.println("27202 - Calculated Fare: $" + String.format("%.2f", finalFare));

        scanner.close();
    }
}