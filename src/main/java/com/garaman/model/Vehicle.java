package com.garaman.model;

public class Vehicle {
    private Integer id;
    private String brand;
    private String model;
    private String year;
    private String color;
    private String licensePlate;
    private Integer customerId;

    public Vehicle() { }

    public Vehicle(Integer id, String brand, String model, String year, String color, String licensePlate, Integer customerId) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.color = color;
        this.licensePlate = licensePlate;
        this.customerId = customerId;
    }
    public Integer getId() { return id; }

    public void setId(Integer id) { this.id = id; }

    public String getBrand() { return brand; }

    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }

    public void setModel(String model) { this.model = model; }

    public String getYear() { return year; }

    public void setYear(String year) { this.year = year; }

    public String getColor() { return color; }

    public void setColor(String color) { this.color = color; }

    public String getLicensePlate() { return licensePlate; }

    public void setLicensePlate(String licensePlate) { this.licensePlate = licensePlate; }

    public Integer getCustomerId() { return customerId; }

    public void setCustomerId(Integer customerId) { this.customerId = customerId; }
}
