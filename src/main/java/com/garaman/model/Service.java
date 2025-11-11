package com.garaman.model;

public class Service {
    private Integer id;
    private String serviceCode;
    private String name;
    private String description;
    private Float price;

    public Service() { }

    public Service(Integer id, String serviceCode, String name, String description, Float price) {
        this.id = id;
        this.serviceCode = serviceCode;
        this.name = name;
        this.description = description;
        this.price = price;
    }
    public Integer getId() { return id; }

    public void setId(Integer id) { this.id = id; }

    public String getServiceCode() { return serviceCode; }

    public void setServiceCode(String serviceCode) { this.serviceCode = serviceCode; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }

    public void setDescription(String description) { this.description = description; }

    public Float getPrice() { return price; }

    public void setPrice(Float price) { this.price = price; }
}
