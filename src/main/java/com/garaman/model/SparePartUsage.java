package com.garaman.model;

public class SparePartUsage {
    private Integer id;
    private Integer quantity;
    private Integer appointmentId;
    private Integer sparePartId;

    private String sparePartName;
    private String partCode;
    private Float totalPrice;
    
    public SparePartUsage() { }

    public SparePartUsage(Integer id, Integer quantity, Integer appointmentId, Integer sparePartId) {
        this.id = id;
        this.quantity = quantity;
        this.appointmentId = appointmentId;
        this.sparePartId = sparePartId;
    }
    public Integer getId() { return id; }

    public void setId(Integer id) { this.id = id; }

    public Integer getQuantity() { return quantity; }

    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public Integer getAppointmentId() { return appointmentId; }

    public void setAppointmentId(Integer appointmentId) { this.appointmentId = appointmentId; }

    public Integer getSparePartId() { return sparePartId; }

    public void setSparePartId(Integer sparePartId) { this.sparePartId = sparePartId; }

	public String getSparePartName() {
		return sparePartName;
	}

	public void setSparePartName(String sparePartName) {
		this.sparePartName = sparePartName;
	}

	public String getPartCode() {
		return partCode;
	}

	public void setPartCode(String partCode) {
		this.partCode = partCode;
	}

	public Float getTotalPrice() {
		return totalPrice;
	}

	public void setTotalPrice(Float totalPrice) {
		this.totalPrice = totalPrice;
	}
    
    
}
