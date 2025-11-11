package com.garaman.model;

public class Technician extends Staff{
    private Integer id;
    private String specialization;
    private Integer staffId;
    private String fullName;


    public Technician() { }

    public Technician(String specialization, Integer staffId) {
        this.specialization = specialization;
        this.staffId = staffId;
    }
    public Integer getId() { return id; }

    public void setId(Integer id) { this.id = id; }

    public String getSpecialization() { return specialization; }

    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public Integer getStaffId() { return staffId; }

    public void setStaffId(Integer staffId) { this.staffId = staffId; }
    
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
}
