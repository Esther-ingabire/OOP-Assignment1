package _27202.Q1;

import java.time.LocalDate;

public class Purchase extends StockItem {
    private LocalDate purchaseDate;
    private int purchasedQuantity;
    private String supplierNamePurchase;

    public Purchase(int id, LocalDate createdDate, LocalDate updatedDate, String warehouseName, String location, String contactNumber, String categoryName, String categoryCode, String supplierName, String supplierEmail, String supplierPhone, String productName, double unitPrice, int stockLimit, int quantityAvailable, int reorderLevel, LocalDate purchaseDate, int purchasedQuantity, String supplierNamePurchase) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode, supplierName, supplierEmail, supplierPhone, productName, unitPrice, stockLimit, quantityAvailable, reorderLevel);
        if (purchasedQuantity <= 0) throw new IllegalArgumentException("Purchased quantity must be > 0");
        if (purchaseDate == null) throw new IllegalArgumentException("Purchase date cannot be null");
        this.purchaseDate = purchaseDate;
        this.purchasedQuantity = purchasedQuantity;
        this.supplierNamePurchase = supplierNamePurchase;
    }

    public LocalDate getPurchaseDate() { return purchaseDate; }
    public void setPurchaseDate(LocalDate purchaseDate) { 
        if (purchaseDate == null) throw new IllegalArgumentException("Purchase date cannot be null");
        this.purchaseDate = purchaseDate; 
    }
    public int getPurchasedQuantity() { return purchasedQuantity; }
    public void setPurchasedQuantity(int purchasedQuantity) { 
        if (purchasedQuantity <= 0) throw new IllegalArgumentException("Purchased quantity must be > 0");
        this.purchasedQuantity = purchasedQuantity; 
    }
    public String getSupplierNamePurchase() { return supplierNamePurchase; }
    public void setSupplierNamePurchase(String supplierNamePurchase) { this.supplierNamePurchase = supplierNamePurchase; }
}