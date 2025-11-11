package com.garaman.model;

public class Customer extends User{
    private Integer id;
    private String customerCode;
    private Integer userId;

    public Customer() { }

    public Customer(Integer id, String customerCode, Integer userId) {
        this.id = id;
        this.customerCode = customerCode;
        this.userId = userId;
    }
    public Integer getId() { return id; }

    public void setId(Integer id) { this.id = id; }

    public String getCustomerCode() { return customerCode; }

    public void setCustomerCode(String customerCode) { this.customerCode = customerCode; }

    public Integer getUserId() { return userId; }

    public void setUserId(Integer userId) { this.userId = userId; }
}
