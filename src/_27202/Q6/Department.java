package _27202.Q6;

import java.time.LocalDate;

public class Department extends Organization {
    private String deptName;
    private String deptCode;
    private String managerName;

    public Department(int id, LocalDate createdDate, LocalDate updatedDate, String orgName, String orgCode, String rssbNumber, String contactEmail, String deptName, String deptCode, String managerName) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail);
        if (deptCode.length() < 3) throw new IllegalArgumentException("Dept code must be >= 3 chars");
        if (deptName == null || deptName.trim().isEmpty()) throw new IllegalArgumentException("Dept name cannot be empty");
        if (managerName == null || managerName.trim().isEmpty()) throw new IllegalArgumentException("Manager name cannot be empty");
        this.deptName = deptName;
        this.deptCode = deptCode;
        this.managerName = managerName;
    }

    public String getDeptName() { return deptName; }
    public void setDeptName(String deptName) { 
        if (deptName == null || deptName.trim().isEmpty()) throw new IllegalArgumentException("Dept name cannot be empty");
        this.deptName = deptName; 
    }
    public String getDeptCode() { return deptCode; }
    public void setDeptCode(String deptCode) { 
        if (deptCode.length() < 3) throw new IllegalArgumentException("Dept code must be >= 3 chars");
        this.deptCode = deptCode; 
    }
    public String getManagerName() { return managerName; }
    public void setManagerName(String managerName) { 
        if (managerName == null || managerName.trim().isEmpty()) throw new IllegalArgumentException("Manager name cannot be empty");
        this.managerName = managerName; 
    }
}