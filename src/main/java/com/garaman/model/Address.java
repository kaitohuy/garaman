package com.garaman.model;

public class Address {
    private Integer id;
    private String streetNumber;
    private String streetName;
    private String ward;
    private String city;
    private String province;

    public Address() { }

    public Address(String streetNumber, String streetName, String ward, String city, String province) {
        this.id = id;
        this.streetNumber = streetNumber;
        this.streetName = streetName;
        this.ward = ward;
        this.city = city;
        this.province = province;
    }
    public Integer getId() { return id; }

    public void setId(Integer id) { this.id = id; }

    public String getStreetNumber() { return streetNumber; }

    public void setStreetNumber(String streetNumber) { this.streetNumber = streetNumber; }

    public String getStreetName() { return streetName; }

    public void setStreetName(String streetName) { this.streetName = streetName; }

    public String getWard() { return ward; }

    public void setWard(String ward) { this.ward = ward; }

    public String getCity() { return city; }

    public void setCity(String city) { this.city = city; }

    public String getProvince() { return province; }

    public void setProvince(String province) { this.province = province; }
}
