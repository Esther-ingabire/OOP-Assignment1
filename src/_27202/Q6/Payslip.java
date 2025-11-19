package _27202.Q6;

import java.time.LocalDate;

public final class Payslip extends Payroll {
    private String payslipNumber;
    private LocalDate issueDate;

    public Payslip(int id, LocalDate createdDate, LocalDate updatedDate, String orgName, String orgCode, String rssbNumber, String contactEmail, String deptName, String deptCode, String managerName, int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered, int month, int year, LocalDate startDate, LocalDate endDate, double basicPay, double transportAllowance, double housingAllowance, double rssbContribution, double payeTax, double loanDeduction, double overtimeHours, double overtimeRate, double bonus, double grossSalary, double totalDeductions, double netSalary, String payslipNumber, LocalDate issueDate) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered, month, year, startDate, endDate, basicPay, transportAllowance, housingAllowance, rssbContribution, payeTax, loanDeduction, overtimeHours, overtimeRate, bonus, grossSalary, totalDeductions, netSalary);
        this.payslipNumber = payslipNumber;
        this.issueDate = issueDate;
    }

    public String getPayslipNumber() { return payslipNumber; }
    public void setPayslipNumber(String payslipNumber) { this.payslipNumber = payslipNumber; }
    public LocalDate getIssueDate() { return issueDate; }
    public void setIssueDate(LocalDate issueDate) { this.issueDate = issueDate; }

    public void generatePayslip() {
        double rssb = getBasicPay() * 0.05;
        double paye = getPayeTax();
        double netSalary = getNetSalary();
        double total = rssb + paye + netSalary;
        
        System.out.println("27202 - PAYSLIP DETAILS");
        System.out.println("27202 - Payslip Number: " + payslipNumber);
        System.out.println("27202 - Issue Date: " + issueDate);
        System.out.println("27202 - RSSB Contribution: RWF " + String.format("%.2f", rssb));
        System.out.println("27202 - PAYE Tax: RWF " + String.format("%.2f", paye));
        System.out.println("27202 - Net Salary: RWF " + String.format("%.2f", netSalary));
        System.out.println("27202 - Total (RSSB + PAYE + Net): RWF " + String.format("%.2f", total));
    }

}