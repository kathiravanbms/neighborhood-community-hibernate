package com.garden.bean;

import jakarta.persistence.*;

@Entity
@Table(name = "GARDENER_TBL")
public class Gardener {

    @Id
    @Column(name = "GARDENER_ID", length = 10)
    private String gardenerId;

    @Column(name = "FULL_NAME", length = 150)
    private String fullName;

    @Column(name = "HOUSE_NO", length = 80)
    private String houseOrApartmentNo;

    @Column(name = "STREET_NAME", length = 150)
    private String streetName;

    @Column(name = "MOBILE", length = 20)
    private String mobile;

    @Column(name = "EMAIL", length = 120)
    private String email;

    @Column(name = "PREFERRED_CATEGORY")
    private String preferredCategory;

    @Column(name = "STATUS")
    private String status;

    // Default constructor (Required for Hibernate)
    public Gardener() {
    }

    // Getters and Setters

    public String getGardenerId() {
        return gardenerId;
    }

    public void setGardenerId(String gardenerId) {
        this.gardenerId = gardenerId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getHouseOrApartmentNo() {
        return houseOrApartmentNo;
    }

    public void setHouseOrApartmentNo(String houseOrApartmentNo) {
        this.houseOrApartmentNo = houseOrApartmentNo;
    }

    public String getStreetName() {
        return streetName;
    }

    public void setStreetName(String streetName) {
        this.streetName = streetName;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPreferredCategory() {
        return preferredCategory;
    }

    public void setPreferredCategory(String preferredCategory) {
        this.preferredCategory = preferredCategory;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}