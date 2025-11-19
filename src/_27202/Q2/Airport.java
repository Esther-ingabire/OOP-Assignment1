package _27202.Q2;

import java.time.LocalDate;

public class Airport extends Entity {
    private String airportName;
    private String code;
    private String location;

    public Airport(int id, LocalDate createdDate, LocalDate updatedDate, String airportName, String code, String location) {
        super(id, createdDate, updatedDate);
        if (!code.matches("[A-Z]{3}")) throw new IllegalArgumentException("Code must be 3 uppercase letters");
        this.airportName = airportName;
        this.code = code;
        this.location = location;
    }

    public String getAirportName() { return airportName; }
    public void setAirportName(String airportName) { this.airportName = airportName; }
    public String getCode() { return code; }
    public void setCode(String code) { 
        if (!code.matches("[A-Z]{3}")) throw new IllegalArgumentException("Code must be 3 uppercase letters");
        this.code = code; 
    }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
}