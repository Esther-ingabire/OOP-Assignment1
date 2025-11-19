package _27202.Q1;

import java.time.LocalDate;

public final class StockReport extends Inventory {
    private LocalDate reportDate;
    private String remarks;

    public StockReport(int id, LocalDate createdDate, LocalDate updatedDate, String warehouseName, String location, String contactNumber, String categoryName, String categoryCode, String supplierName, String supplierEmail, String supplierPhone, String productName, double unitPrice, int stockLimit, int quantityAvailable, int reorderLevel, LocalDate purchaseDate, int purchasedQuantity, String supplierNamePurchase, LocalDate saleDate, int soldQuantity, String customerName, int totalItems, double stockValue, LocalDate reportDate, String remarks) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode, supplierName, supplierEmail, supplierPhone, productName, unitPrice, stockLimit, quantityAvailable, reorderLevel, purchaseDate, purchasedQuantity, supplierNamePurchase, saleDate, soldQuantity, customerName, totalItems, stockValue);
        this.reportDate = reportDate;
        this.remarks = remarks;
    }

    public LocalDate getReportDate() { return reportDate; }
    public void setReportDate(LocalDate reportDate) { this.reportDate = reportDate; }
    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public void generateReport() {
        double totalSalesValue = getSoldQuantity() * getUnitPrice();
        
        System.out.println("27202 - STOCK AND SALES SUMMARY REPORT");
        System.out.println("27202 - Report Date: " + reportDate);
        System.out.println("27202 - Product: " + getProductName());
        System.out.println("27202 - Total Stock: " + getTotalItems() + " items");
        System.out.println("27202 - Total Stock Value: $" + getStockValue());
        System.out.println("27202 - Total Sales: " + getSoldQuantity() + " items sold for $" + totalSalesValue);
        System.out.println("27202 - Remarks: " + remarks);
    }


}