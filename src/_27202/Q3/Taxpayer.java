package _27202.Q3;

import java.time.LocalDate;

public class Taxpayer extends TaxCategory {
    private String tin;
    private String taxpayerName;
    private String address;

    public Taxpayer(int id, LocalDate createdDate, LocalDate updatedDate, String authorityName, String region, String email, String categoryName, double rate, String code, String tin, String taxpayerName, String address) throws TaxDataException {
        super(id, createdDate, updatedDate, authorityName, region, email, categoryName, rate, code);
        if (!tin.matches("\\d{9}")) throw new TaxDataException("TIN must be exactly 9 digits");
        if (taxpayerName == null || taxpayerName.trim().isEmpty()) throw new TaxDataException("Taxpayer name cannot be empty");
        if (address == null || address.trim().isEmpty()) throw new TaxDataException("Address cannot be empty");
        this.tin = tin;
        this.taxpayerName = taxpayerName;
        this.address = address;
    }

    public String getTin() { return tin; }
    public void setTin(String tin) throws TaxDataException { 
        if (!tin.matches("\\d{9}")) throw new TaxDataException("TIN must be exactly 9 digits");
        this.tin = tin; 
    }
    public String getTaxpayerName() { return taxpayerName; }
    public void setTaxpayerName(String taxpayerName) throws TaxDataException { 
        if (taxpayerName == null || taxpayerName.trim().isEmpty()) throw new TaxDataException("Taxpayer name cannot be empty");
        this.taxpayerName = taxpayerName; 
    }
    public String getAddress() { return address; }
    public void setAddress(String address) throws TaxDataException { 
        if (address == null || address.trim().isEmpty()) throw new TaxDataException("Address cannot be empty");
        this.address = address; 
    }
}