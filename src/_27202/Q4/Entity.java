package _27202.Q4;

import java.time.LocalDate;

public class Entity {
    private int id;
    private LocalDate createdDate;
    private LocalDate updatedDate;

    public Entity(int id, LocalDate createdDate, LocalDate updatedDate) {
        if (id <= 0) throw new IllegalArgumentException("ID must be > 0");
        if (createdDate == null || updatedDate == null) throw new IllegalArgumentException("Dates cannot be null");
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }

    public int getId() { return id; }
    public void setId(int id) { 
        if (id <= 0) throw new IllegalArgumentException("ID must be > 0");
        this.id = id; 
    }
    public LocalDate getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDate createdDate) { 
        if (createdDate == null) throw new IllegalArgumentException("Created date cannot be null");
        this.createdDate = createdDate; 
    }
    public LocalDate getUpdatedDate() { return updatedDate; }
    public void setUpdatedDate(LocalDate updatedDate) { 
        if (updatedDate == null) throw new IllegalArgumentException("Updated date cannot be null");
        this.updatedDate = updatedDate; 
    }
}