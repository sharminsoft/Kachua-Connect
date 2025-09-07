package com.itstore.kachuaconnect.ModelClasses;

public class EmargencyContactModel {

    String officerName;
    String officerDesignation;
    String contactNumber;
    String email;
    String officerImage;

    public EmargencyContactModel() {
    }

    public EmargencyContactModel(String officerName, String officerDesignation, String contactNumber, String email, String officerImage) {
        this.officerName = officerName;
        this.officerDesignation = officerDesignation;
        this.contactNumber = contactNumber;
        this.email = email;
        this.officerImage = officerImage;
    }

    public String getOfficerName() {
        return officerName;
    }

    public void setOfficerName(String officerName) {
        this.officerName = officerName;
    }

    public String getOfficerDesignation() {
        return officerDesignation;
    }

    public void setOfficerDesignation(String officerDesignation) {
        this.officerDesignation = officerDesignation;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getOfficerImage() {
        return officerImage;
    }

    public void setOfficerImage(String officerImage) {
        this.officerImage = officerImage;
    }
}
