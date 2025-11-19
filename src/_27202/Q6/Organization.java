package _27202.Q6;

import java.time.LocalDate;

public class Organization extends Entity {
    private String orgName;
    private String orgCode;
    private String rssbNumber;
    private String contactEmail;

    public Organization(int id, LocalDate createdDate, LocalDate updatedDate, String orgName, String orgCode, String rssbNumber, String contactEmail) {
        super(id, createdDate, updatedDate);
        if (orgCode.length() < 3) throw new IllegalArgumentException("Org code must be >= 3 chars");
        if (!rssbNumber.matches("\\d{8}")) throw new IllegalArgumentException("RSSB number must be exactly 8 digits");
        if (!contactEmail.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) throw new IllegalArgumentException("Invalid email format");
        this.orgName = orgName;
        this.orgCode = orgCode;
        this.rssbNumber = rssbNumber;
        this.contactEmail = contactEmail;
    }

    public String getOrgName() { return orgName; }
    public void setOrgName(String orgName) { this.orgName = orgName; }
    public String getOrgCode() { return orgCode; }
    public void setOrgCode(String orgCode) { 
        if (orgCode.length() < 3) throw new IllegalArgumentException("Org code must be >= 3 chars");
        this.orgCode = orgCode; 
    }
    public String getRssbNumber() { return rssbNumber; }
    public void setRssbNumber(String rssbNumber) { 
        if (!rssbNumber.matches("\\d{8}")) throw new IllegalArgumentException("RSSB number must be exactly 8 digits");
        this.rssbNumber = rssbNumber; 
    }
    public String getContactEmail() { return contactEmail; }
    public void setContactEmail(String contactEmail) { 
        if (!contactEmail.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) throw new IllegalArgumentException("Invalid email format");
        this.contactEmail = contactEmail; 
    }
}