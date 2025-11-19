package _27202.Q1;

import java.time.LocalDate;

public class Category extends Warehouse {
    private String categoryName;
    private String categoryCode;

    public Category(int id, LocalDate createdDate, LocalDate updatedDate, String warehouseName, String location, String contactNumber, String categoryName, String categoryCode) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber);
        if (!categoryCode.matches("[a-zA-Z0-9]{3,}")) throw new IllegalArgumentException("Code must be alphanumeric and >= 3 chars");
        this.categoryName = categoryName;
        this.categoryCode = categoryCode;
    }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }
    public String getCategoryCode() { return categoryCode; }
    public void setCategoryCode(String categoryCode) { 
        if (!categoryCode.matches("[a-zA-Z0-9]{3,}")) throw new IllegalArgumentException("Code must be alphanumeric and >= 3 chars");
        this.categoryCode = categoryCode; 
    }
}