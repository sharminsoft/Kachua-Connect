package com.itstore.kachuaconnect.ModelClasses;

public class AmbulanceDriverModel {
    private String driverName;
    private String address;
    private String contact1;
    private String contact2;

    public AmbulanceDriverModel() {
        // Default constructor for Firestore
    }

    public AmbulanceDriverModel(String driverName, String address, String contact1, String contact2) {
        this.driverName = driverName;
        this.address = address;
        this.contact1 = contact1;
        this.contact2 = contact2;
    }

    // Getter and Setter Methods
    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getContact1() {
        return contact1;
    }

    public void setContact1(String contact1) {
        this.contact1 = contact1;
    }

    public String getContact2() {
        return contact2;
    }

    public void setContact2(String contact2) {
        this.contact2 = contact2;
    }
}

