package com.garaman.model;

public class PersonName {
    private Integer id;
    private String lastName;
    private String middleName;
    private String firstName;

    public PersonName() { }

    public PersonName(String lastName, String middleName, String firstName) {
        this.lastName = lastName;
        this.middleName = middleName;
        this.firstName = firstName;
    }
    public Integer getId() { return id; }

    public void setId(Integer id) { this.id = id; }

    public String getLastName() { return lastName; }

    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getMiddleName() { return middleName; }

    public void setMiddleName(String middleName) { this.middleName = middleName; }

    public String getFirstName() { return firstName; }

    public void setFirstName(String firstName) { this.firstName = firstName; }
}
