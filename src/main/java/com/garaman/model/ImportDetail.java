package com.garaman.model;

public class ImportDetail {
    private Integer id;
    private Integer quantity;
    private Integer importReceiptId;
    private Integer sparePartId;

    public ImportDetail() { }

    public ImportDetail(Integer id, Integer quantity, Integer importReceiptId, Integer sparePartId) {
        this.id = id;
        this.quantity = quantity;
        this.importReceiptId = importReceiptId;
        this.sparePartId = sparePartId;
    }
    public Integer getId() { return id; }

    public void setId(Integer id) { this.id = id; }

    public Integer getQuantity() { return quantity; }

    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public Integer getImportReceiptId() { return importReceiptId; }

    public void setImportReceiptId(Integer importReceiptId) { this.importReceiptId = importReceiptId; }

    public Integer getSparePartId() { return sparePartId; }

    public void setSparePartId(Integer sparePartId) { this.sparePartId = sparePartId; }
}
