package _27202.Q6;

import java.time.LocalDate;

public class PayrollPeriod extends Employee {
    private int month;
    private int year;
    private LocalDate startDate;
    private LocalDate endDate;

    public PayrollPeriod(int id, LocalDate createdDate, LocalDate updatedDate, String orgName, String orgCode, String rssbNumber, String contactEmail, String deptName, String deptCode, String managerName, int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered, int month, int year, LocalDate startDate, LocalDate endDate) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered);
        if (month < 1 || month > 12) throw new IllegalArgumentException("Month must be 1-12");
        if (year < 2000) throw new IllegalArgumentException("Year must be >= 2000");
        if (startDate == null || endDate == null) throw new IllegalArgumentException("Dates cannot be null");
        this.month = month;
        this.year = year;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public int getMonth() { return month; }
    public void setMonth(int month) { 
        if (month < 1 || month > 12) throw new IllegalArgumentException("Month must be 1-12");
        this.month = month; 
    }
    public int getYear() { return year; }
    public void setYear(int year) { 
        if (year < 2000) throw new IllegalArgumentException("Year must be >= 2000");
        this.year = year; 
    }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { 
        if (startDate == null) throw new IllegalArgumentException("Start date cannot be null");
        this.startDate = startDate; 
    }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { 
        if (endDate == null) throw new IllegalArgumentException("End date cannot be null");
        this.endDate = endDate; 
    }
}