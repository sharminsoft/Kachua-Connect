package com.itstore.kachuaconnect.ModelClasses;

public class CourierModel {
    private String courierName;
    private String contactNumber;
    private String address;
    private String imageUrl;

    // Empty constructor required for Firestore
    public CourierModel() {
    }

    public CourierModel(String courierName, String contactNumber, String address, String imageUrl) {
        this.courierName = courierName;
        this.contactNumber = contactNumber;
        this.address = address;
        this.imageUrl = imageUrl;
    }

    public String getCourierName() {
        return courierName;
    }

    public void setCourierName(String courierName) {
        this.courierName = courierName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}

