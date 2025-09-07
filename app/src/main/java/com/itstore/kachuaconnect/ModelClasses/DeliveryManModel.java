package com.itstore.kachuaconnect.ModelClasses;


public class DeliveryManModel {
    private String name;
    private String address;
    private String contact;
    private String imageUrl;

    // Empty constructor required for Firestore
    public DeliveryManModel() {
    }

    public DeliveryManModel(String name, String address, String contact, String imageUrl) {
        this.name = name;
        this.address = address;
        this.contact = contact;
        this.imageUrl = imageUrl;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}

