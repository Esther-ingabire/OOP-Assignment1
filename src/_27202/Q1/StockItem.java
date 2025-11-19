package _27202.Q1;

import java.time.LocalDate;

public class StockItem extends Product {
    private int quantityAvailable;
    private int reorderLevel;

    public StockItem(int id, LocalDate createdDate, LocalDate updatedDate, String warehouseName, String location, String contactNumber, String categoryName, String categoryCode, String supplierName, String supplierEmail, String supplierPhone, String productName, double unitPrice, int stockLimit, int quantityAvailable, int reorderLevel) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode, supplierName, supplierEmail, supplierPhone, productName, unitPrice, stockLimit);
        if (quantityAvailable < 0 || reorderLevel < 0) throw new IllegalArgumentException("Values must be >= 0");
        this.quantityAvailable = quantityAvailable;
        this.reorderLevel = reorderLevel;
    }

    public int getQuantityAvailable() { return quantityAvailable; }
    public void setQuantityAvailable(int quantityAvailable) { 
        if (quantityAvailable < 0) throw new IllegalArgumentException("Quantity must be >= 0");
        this.quantityAvailable = quantityAvailable; 
    }
    public int getReorderLevel() { return reorderLevel; }
    public void setReorderLevel(int reorderLevel) { 
        if (reorderLevel < 0) throw new IllegalArgumentException("Reorder level must be >= 0");
        this.reorderLevel = reorderLevel; 
    }
}