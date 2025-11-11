package com.garaman.model;

import java.time.LocalDate;

public class User {
    private Integer id;
    private LocalDate dateOfBirth;
    private String phone;
    private String email;
    private Integer personNameId;
    private Integer accountId;
    private Integer addressId;

    public User() { }

    public User(LocalDate dateOfBirth, String phone, String email, Integer personNameId, Integer accountId, Integer addressId) {
        this.dateOfBirth = dateOfBirth;
        this.phone = phone;
        this.email = email;
        this.personNameId = personNameId;
        this.accountId = accountId;
        this.addressId = addressId;
    }
    public Integer getId() { return id; }

    public void setId(Integer id) { this.id = id; }

    public LocalDate getDateOfBirth() { return dateOfBirth; }

    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getPhone() { return phone; }

    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = email; }

    public Integer getPersonNameId() { return personNameId; }

    public void setPersonNameId(Integer personNameId) { this.personNameId = personNameId; }

    public Integer getAccountId() { return accountId; }

    public void setAccountId(Integer accountId) { this.accountId = accountId; }

    public Integer getAddressId() { return addressId; }

    public void setAddressId(Integer addressId) { this.addressId = addressId; }
}
