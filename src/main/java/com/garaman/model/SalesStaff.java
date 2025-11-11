package com.garaman.model;

public class SalesStaff extends Staff{
    private Integer id;
    private Integer staffId;

    public SalesStaff() { }

    public SalesStaff(Integer staffId) {
        this.staffId = staffId;
    }
    public Integer getId() { return id; }

    public void setId(Integer id) { this.id = id; }

    public Integer getStaffId() { return staffId; }

    public void setStaffId(Integer staffId) { this.staffId = staffId; }
}
