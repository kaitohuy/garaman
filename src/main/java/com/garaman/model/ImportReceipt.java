package com.garaman.model;

import java.time.LocalDate;

public class ImportReceipt {
    private Integer id;
    private String receiptCode;
    private LocalDate createdAt;
    private Float totalPrice;
    private Integer wareHouseStaffId;
    private Integer supplierId;

    public ImportReceipt() { }

    public ImportReceipt(Integer id, String receiptCode, LocalDate createdAt, Float totalPrice, Integer wareHouseStaffId, Integer supplierId) {
        this.id = id;
        this.receiptCode = receiptCode;
        this.createdAt = createdAt;
        this.totalPrice = totalPrice;
        this.wareHouseStaffId = wareHouseStaffId;
        this.supplierId = supplierId;
    }
    public Integer getId() { return id; }

    public void setId(Integer id) { this.id = id; }

    public String getReceiptCode() { return receiptCode; }

    public void setReceiptCode(String receiptCode) { this.receiptCode = receiptCode; }

    public LocalDate getCreatedAt() { return createdAt; }

    public void setCreatedAt(LocalDate createdAt) { this.createdAt = createdAt; }

    public Float getTotalPrice() { return totalPrice; }

    public void setTotalPrice(Float totalPrice) { this.totalPrice = totalPrice; }

    public Integer getWareHouseStaffId() { return wareHouseStaffId; }

    public void setWareHouseStaffId(Integer wareHouseStaffId) { this.wareHouseStaffId = wareHouseStaffId; }

    public Integer getSupplierId() { return supplierId; }

    public void setSupplierId(Integer supplierId) { this.supplierId = supplierId; }
}
