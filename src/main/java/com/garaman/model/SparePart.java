package com.garaman.model;

public class SparePart {
    private Integer id;
    private String partCode;
    private String name;
    private Integer quantity;
    private Float unitPrice;

    public SparePart() { }

    public SparePart(Integer id, String partCode, String name, Integer quantity, Float unitPrice) {
        this.id = id;
        this.partCode = partCode;
        this.name = name;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }
    public Integer getId() { return id; }

    public void setId(Integer id) { this.id = id; }

    public String getPartCode() { return partCode; }

    public void setPartCode(String partCode) { this.partCode = partCode; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public Integer getQuantity() { return quantity; }

    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public Float getUnitPrice() { return unitPrice; }

    public void setUnitPrice(Float unitPrice) { this.unitPrice = unitPrice; }
}
