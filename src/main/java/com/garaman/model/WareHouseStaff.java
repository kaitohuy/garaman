package com.garaman.model;

public class WareHouseStaff {
    private Integer id;
    private Integer staffId;

    public WareHouseStaff() { }

    public WareHouseStaff(Integer id, Integer staffId) {
        this.id = id;
        this.staffId = staffId;
    }
    public Integer getId() { return id; }

    public void setId(Integer id) { this.id = id; }

    public Integer getStaffId() { return staffId; }

    public void setStaffId(Integer staffId) { this.staffId = staffId; }
}
