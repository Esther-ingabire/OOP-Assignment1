package _27202.Q3;

import java.time.LocalDate;

public class TaxAuthority extends Entity {
    private String authorityName;
    private String region;
    private String email;

    public TaxAuthority(int id, LocalDate createdDate, LocalDate updatedDate, String authorityName, String region, String email) throws TaxDataException {
        super(id, createdDate, updatedDate);
        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) throw new TaxDataException("Invalid email format");
        this.authorityName = authorityName;
        this.region = region;
        this.email = email;
    }

    public String getAuthorityName() { return authorityName; }
    public void setAuthorityName(String authorityName) { this.authorityName = authorityName; }
    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
    public String getEmail() { return email; }
    public void setEmail(String email) throws TaxDataException { 
        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) throw new TaxDataException("Invalid email format");
        this.email = email; 
    }
}