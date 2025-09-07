package com.itstore.kachuaconnect.ModelClasses;

public class NurseModel {
    private String nurseName;
    private String workplace;
    private String contactNumber;
    private String address;
    private String about;
    private String imageUrl;

    // Default constructor for Firestore
    public NurseModel() {
    }

    public NurseModel(String nurseName, String workplace, String contactNumber, String address, String about, String imageUrl) {
        this.nurseName = nurseName;
        this.workplace = workplace;
        this.contactNumber = contactNumber;
        this.address = address;
        this.about = about;
        this.imageUrl = imageUrl;
    }

    public String getNurseName() {
        return nurseName;
    }

    public void setNurseName(String nurseName) {
        this.nurseName = nurseName;
    }

    public String getWorkplace() {
        return workplace;
    }

    public void setWorkplace(String workplace) {
        this.workplace = workplace;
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

    public String getAbout() {
        return about;
    }

    public void setAbout(String about) {
        this.about = about;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}

