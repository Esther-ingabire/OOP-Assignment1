package _27202.Q4;

import java.time.LocalDate;

public class Department extends Organization {
    private String deptName;
    private String deptCode;

    public Department(int id, LocalDate createdDate, LocalDate updatedDate, String orgName, String address, String contactEmail, String deptName, String deptCode) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail);
        if (!deptCode.matches("[a-zA-Z0-9]{3,}")) throw new IllegalArgumentException("Code must be alphanumeric and >= 3 chars");
        this.deptName = deptName;
        this.deptCode = deptCode;
    }

    public String getDeptName() { return deptName; }
    public void setDeptName(String deptName) { this.deptName = deptName; }
    public String getDeptCode() { return deptCode; }
    public void setDeptCode(String deptCode) { 
        if (!deptCode.matches("[a-zA-Z0-9]{3,}")) throw new IllegalArgumentException("Code must be alphanumeric and >= 3 chars");
        this.deptCode = deptCode; 
    }
}