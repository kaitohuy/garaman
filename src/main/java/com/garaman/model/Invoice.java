package com.garaman.model;

import java.time.LocalDate;

public class Invoice {
    private Integer id;
    private String invoiceCode;
    private LocalDate date;
    private Float price;
    private Integer appointmentId;
    private Integer salesStaffId;

    public Invoice() { }

    public Invoice(Integer id, String invoiceCode, LocalDate date, Float price, Integer appointmentId, Integer salesStaffId) {
        this.id = id;
        this.invoiceCode = invoiceCode;
        this.date = date;
        this.price = price;
        this.appointmentId = appointmentId;
        this.salesStaffId = salesStaffId;
    }
    public Integer getId() { return id; }

    public void setId(Integer id) { this.id = id; }

    public String getInvoiceCode() { return invoiceCode; }

    public void setInvoiceCode(String invoiceCode) { this.invoiceCode = invoiceCode; }

    public LocalDate getDate() { return date; }

    public void setDate(LocalDate date) { this.date = date; }

    public Float getPrice() { return price; }

    public void setPrice(Float price) { this.price = price; }

    public Integer getAppointmentId() { return appointmentId; }

    public void setAppointmentId(Integer appointmentId) { this.appointmentId = appointmentId; }

    public Integer getSalesStaffId() { return salesStaffId; }

    public void setSalesStaffId(Integer salesStaffId) { this.salesStaffId = salesStaffId; }
}
