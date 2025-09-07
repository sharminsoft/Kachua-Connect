package com.itstore.kachuaconnect.ModelClasses;

public class MediaModel {
    private String name;
    private String about;
    private String phone;
    private String imageUrl;

    // Default constructor (required for Firestore)
    public MediaModel() {}

    // Parameterized constructor
    public MediaModel(String name, String about, String phone, String imageUrl) {
        this.name = name;
        this.about = about;
        this.phone = phone;
        this.imageUrl = imageUrl;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAbout() {
        return about;
    }

    public void setAbout(String about) {
        this.about = about;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}

