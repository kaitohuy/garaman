package com.garaman.model;

public class Manager extends Staff{
    private Integer id;
    private Integer staffId;

    public Manager() { }

    public Manager(Integer id, Integer staffId) {
        this.id = id;
        this.staffId = staffId;
    }
    public Integer getId() { return id; }

    public void setId(Integer id) { this.id = id; }

    public Integer getStaffId() { return staffId; }

    public void setStaffId(Integer staffId) { this.staffId = staffId; }
}
