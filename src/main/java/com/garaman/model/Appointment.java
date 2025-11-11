package com.garaman.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public class Appointment {
    private Integer id;
    private String appointmentCode;
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
    private LocalDateTime createdDate;
    private String note;
    private String status;
    private Integer vehicleId;
    private Integer customerId;
    List<Integer> serviceAssignments;
    List<Integer> sparePartUsages;
    private String customerName;   
    private String customerPhone;  
    
    public Appointment() { }

    public Integer getId() { return id; }

    public void setId(Integer id) { this.id = id; }

    public String getAppointmentCode() { return appointmentCode; }

    public void setAppointmentCode(String appointmentCode) { this.appointmentCode = appointmentCode; }

    public LocalDate getAppointmentDate() { return appointmentDate; }

    public void setAppointmentDate(LocalDate appointmentDate) { this.appointmentDate = appointmentDate; }

    public LocalDateTime getCreatedDate() { return createdDate; }

    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }

    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    public Integer getVehicleId() { return vehicleId; }

    public void setVehicleId(Integer vehicleId) { this.vehicleId = vehicleId; }

    public Integer getCustomerId() { return customerId; }

    public void setCustomerId(Integer customerId) { this.customerId = customerId; }

	public LocalTime getAppointmentTime() {
		return appointmentTime;
	}

	public void setAppointmentTime(LocalTime appointmentTime) {
		this.appointmentTime = appointmentTime;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public List<Integer> getServiceAssignments() {
		return serviceAssignments;
	}

	public void setServiceAssignments(List<Integer> serviceAssignments) {
		this.serviceAssignments = serviceAssignments;
	}

	public List<Integer> getSparePartUsages() {
		return sparePartUsages;
	}

	public void setSparePartUsages(List<Integer> sparePartUsages) {
		this.sparePartUsages = sparePartUsages;
	}

	public String getCustomerName() { return customerName; }
	public void setCustomerName(String customerName) { this.customerName = customerName; }

	public String getCustomerPhone() { return customerPhone; }
	public void setCustomerPhone(String customerPhone) { this.customerPhone = customerPhone; }
    
}
