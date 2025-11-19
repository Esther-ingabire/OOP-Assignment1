package _27202.Q3;

import java.time.LocalDate;

public final class TaxRecord extends Payment {
    private String receiptNo;
    private double totalTax;

    public TaxRecord(int id, LocalDate createdDate, LocalDate updatedDate, String authorityName, String region,
            String email, String categoryName, double rate, String code, String tin, String taxpayerName,
            String address, String employerName, String employerTIN, String contact, String employeeName, double salary,
            String employeeTIN, String declarationMonth, double totalIncome, LocalDate assessmentDate,
            double assessedTax, LocalDate paymentDate, double paymentAmount, String receiptNo, double totalTax)
            throws TaxDataException {
        super(id, createdDate, updatedDate, authorityName, region, email, categoryName, rate, code, tin, taxpayerName,
                address, employerName, employerTIN, contact, employeeName, salary, employeeTIN, declarationMonth,
                totalIncome, assessmentDate, assessedTax, paymentDate, paymentAmount);
        this.receiptNo = receiptNo;
        this.totalTax = totalTax;
    }

    public String getReceiptNo() {
        return receiptNo;
    }

    public void setReceiptNo(String receiptNo) {
        this.receiptNo = receiptNo;
    }

    public double getTotalTax() {
        return totalTax;
    }

    public void setTotalTax(double totalTax) {
        this.totalTax = totalTax;
    }

    public double computeTax() {
        double credits = getSalary() * 0.05; // 5% tax credits
        return getSalary() * getRate() - credits;
    }

}