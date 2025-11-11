package com.garaman.model;

public class Supplier {
    private Integer id;
    private String supplierCode;
    private String name;
    private String phone;
    private Integer addressId;

    public Supplier() { }

    public Supplier(Integer id, String supplierCode, String name, String phone, Integer addressId) {
        this.id = id;
        this.supplierCode = supplierCode;
        this.name = name;
        this.phone = phone;
        this.addressId = addressId;
    }
    public Integer getId() { return id; }

    public void setId(Integer id) { this.id = id; }

    public String getSupplierCode() { return supplierCode; }

    public void setSupplierCode(String supplierCode) { this.supplierCode = supplierCode; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }

    public void setPhone(String phone) { this.phone = phone; }

    public Integer getAddressId() { return addressId; }

    public void setAddressId(Integer addressId) { this.addressId = addressId; }
}
