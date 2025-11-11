package com.garaman.model;

public class Staff extends User {
    private Integer id;
    private String staffCode;
    private String position;
    private Integer userId;

    public Staff() { }

    public Staff(Integer id, String staffCode, String position, Integer userId) {
        this.id = id;
        this.staffCode = staffCode;
        this.position = position;
        this.userId = userId;
    }
    public Integer getId() { return id; }

    public void setId(Integer id) { this.id = id; }

    public String getStaffCode() { return staffCode; }

    public void setStaffCode(String staffCode) { this.staffCode = staffCode; }

    public String getPosition() { return position; }

    public void setPosition(String position) { this.position = position; }

    public Integer getUserId() { return userId; }

    public void setUserId(Integer userId) { this.userId = userId; }
}
