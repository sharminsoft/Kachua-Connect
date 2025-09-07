package com.itstore.kachuaconnect.ModelClasses;

public class HospitalModel {
    private String hospitalName;
    private String hospitalAddress;
    private String hospitalContactNumber;
    private String aboutHospital;
    private String hospitalImageUrl;

    // Constructor
    public HospitalModel() {
        // Empty constructor required for Firestore
    }

    public HospitalModel(String hospitalName, String hospitalAddress, String hospitalContactNumber, String aboutHospital, String hospitalImageUrl) {
        this.hospitalName = hospitalName;
        this.hospitalAddress = hospitalAddress;
        this.hospitalContactNumber = hospitalContactNumber;
        this.aboutHospital = aboutHospital;
        this.hospitalImageUrl = hospitalImageUrl;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public String getHospitalAddress() {
        return hospitalAddress;
    }

    public void setHospitalAddress(String hospitalAddress) {
        this.hospitalAddress = hospitalAddress;
    }

    public String getHospitalContactNumber() {
        return hospitalContactNumber;
    }

    public void setHospitalContactNumber(String hospitalContactNumber) {
        this.hospitalContactNumber = hospitalContactNumber;
    }

    public String getAboutHospital() {
        return aboutHospital;
    }

    public void setAboutHospital(String aboutHospital) {
        this.aboutHospital = aboutHospital;
    }

    public String getHospitalImageUrl() {
        return hospitalImageUrl;
    }

    public void setHospitalImageUrl(String hospitalImageUrl) {
        this.hospitalImageUrl = hospitalImageUrl;
    }
}
