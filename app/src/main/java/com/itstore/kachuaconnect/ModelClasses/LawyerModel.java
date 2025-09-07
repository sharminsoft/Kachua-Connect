package com.itstore.kachuaconnect.ModelClasses;


public class LawyerModel {
    private String name;
    private String workplace;
    private String address;
    private String phone;
    private String description;
    private String imageUrl;

    public LawyerModel() {
        // Default constructor required for calls to DataSnapshot.getValue()
    }

    public LawyerModel(String name, String workplace, String address, String phone, String description, String imageUrl) {
        this.name = name;
        this.workplace = workplace;
        this.address = address;
        this.phone = phone;
        this.description = description;
        this.imageUrl = imageUrl;
    }

    public String getName() {
        return name;
    }

    public String getWorkplace() {
        return workplace;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }

    public String getDescription() {
        return description;
    }

    public String getImageUrl() {
        return imageUrl;
    }
}

