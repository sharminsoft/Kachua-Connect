package com.itstore.kachuaconnect.ModelClasses;


public class TransportModel {
    private String transportType;
    private String name;
    private String address;
    private String phone;
    private String imageUrl;

    public TransportModel() {
        // Required empty constructor for Firestore
    }

    public TransportModel(String transportType, String name, String address, String phone, String imageUrl) {
        this.transportType = transportType;
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.imageUrl = imageUrl;
    }

    public String getTransportType() {
        return transportType;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }

    public String getImageUrl() {
        return imageUrl;
    }
}

