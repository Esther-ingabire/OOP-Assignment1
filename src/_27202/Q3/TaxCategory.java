package _27202.Q3;

import java.time.LocalDate;

public class TaxCategory extends TaxAuthority {
    private String categoryName;
    private double rate;
    private String code;

    public TaxCategory(int id, LocalDate createdDate, LocalDate updatedDate, String authorityName, String region, String email, String categoryName, double rate, String code) throws TaxDataException {
        super(id, createdDate, updatedDate, authorityName, region, email);
        if (rate <= 0) throw new TaxDataException("Rate must be > 0");
        if (code.length() < 3) throw new TaxDataException("Code must be >= 3 characters");
        this.categoryName = categoryName;
        this.rate = rate;
        this.code = code;
    }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }
    public double getRate() { return rate; }
    public void setRate(double rate) throws TaxDataException { 
        if (rate <= 0) throw new TaxDataException("Rate must be > 0");
        this.rate = rate; 
    }
    public String getCode() { return code; }
    public void setCode(String code) throws TaxDataException { 
        if (code.length() < 3) throw new TaxDataException("Code must be >= 3 characters");
        this.code = code; 
    }
}