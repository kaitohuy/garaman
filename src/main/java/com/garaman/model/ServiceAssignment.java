package com.garaman.model;

public class ServiceAssignment {
    private Integer id;
    private java.time.LocalDate date;
    private Integer serviceId;
    private Integer appointmentId;
    private Integer technicianId;

    private String serviceName;
    private String serviceDescription;
    private Float servicePrice;
    
    public ServiceAssignment() { }

    public ServiceAssignment(Integer id, java.time.LocalDate date, Integer serviceId, Integer appointmentId, Integer technicianId) {
        this.id = id;
        this.date = date;
        this.serviceId = serviceId;
        this.appointmentId = appointmentId;
        this.technicianId = technicianId;
    }
    
    public Integer getId() { return id; }

    public void setId(Integer id) { this.id = id; }

    public java.time.LocalDate getDate() { return date; }

    public void setDate(java.time.LocalDate date) { this.date = date; }

    public Integer getServiceId() { return serviceId; }

    public void setServiceId(Integer serviceId) { this.serviceId = serviceId; }

    public Integer getAppointmentId() { return appointmentId; }

    public void setAppointmentId(Integer appointmentId) { this.appointmentId = appointmentId; }

    public Integer getTechnicianId() { return technicianId; }

    public void setTechnicianId(Integer technicianId) { this.technicianId = technicianId; }

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public String getServiceDescription() {
		return serviceDescription;
	}

	public void setServiceDescription(String serviceDescription) {
		this.serviceDescription = serviceDescription;
	}

	public Float getServicePrice() {
		return servicePrice;
	}

	public void setServicePrice(Float servicePrice) {
		this.servicePrice = servicePrice;
	}
    
    
}
