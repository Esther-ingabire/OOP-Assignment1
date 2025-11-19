package _27202.Q6;

import java.time.LocalDate;

public class Deduction extends SalaryStructure {
    private double rssbContribution;
    private double payeTax;
    private double loanDeduction;

    public Deduction(int id, LocalDate createdDate, LocalDate updatedDate, String orgName, String orgCode, String rssbNumber, String contactEmail, String deptName, String deptCode, String managerName, int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered, int month, int year, LocalDate startDate, LocalDate endDate, double basicPay, double transportAllowance, double housingAllowance, double rssbContribution, double payeTax, double loanDeduction) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered, month, year, startDate, endDate, basicPay, transportAllowance, housingAllowance);
        if (rssbContribution < 0) throw new IllegalArgumentException("RSSB contribution must be >= 0");
        if (payeTax < 0) throw new IllegalArgumentException("PAYE tax must be >= 0");
        if (loanDeduction < 0) throw new IllegalArgumentException("Loan deduction must be >= 0");
        this.rssbContribution = rssbContribution;
        this.payeTax = payeTax;
        this.loanDeduction = loanDeduction;
    }

    public double getRssbContribution() { return rssbContribution; }
    public void setRssbContribution(double rssbContribution) { 
        if (rssbContribution < 0) throw new IllegalArgumentException("RSSB contribution must be >= 0");
        this.rssbContribution = rssbContribution; 
    }
    public double getPayeTax() { return payeTax; }
    public void setPayeTax(double payeTax) { 
        if (payeTax < 0) throw new IllegalArgumentException("PAYE tax must be >= 0");
        this.payeTax = payeTax; 
    }
    public double getLoanDeduction() { return loanDeduction; }
    public void setLoanDeduction(double loanDeduction) { 
        if (loanDeduction < 0) throw new IllegalArgumentException("Loan deduction must be >= 0");
        this.loanDeduction = loanDeduction; 
    }
}