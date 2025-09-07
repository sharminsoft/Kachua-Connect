package com.itstore.kachuaconnect.ModelClasses;

import java.util.ArrayList;

public class DoctorModel {
    private String doctorName;
    private String specialist;
    private String workplace;
    private String contactNumber;
    private String treatment;
    private String image;
    private ArrayList<String> chambers;

    // Default constructor for Firestore
    public DoctorModel() {
    }

    public DoctorModel(String doctorName, String specialist, String workplace, String contactNumber, String treatment, String image, ArrayList<String> chambers) {
        this.doctorName = doctorName;
        this.specialist = specialist;
        this.workplace = workplace;
        this.contactNumber = contactNumber;
        this.treatment = treatment;
        this.image = image;
        this.chambers = chambers;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getSpecialist() {
        return specialist;
    }

    public void setSpecialist(String specialist) {
        this.specialist = specialist;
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

    public String getTreatment() {
        return treatment;
    }

    public void setTreatment(String treatment) {
        this.treatment = treatment;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public ArrayList<String> getChambers() {
        return chambers;
    }

    public void setChambers(ArrayList<String> chambers) {
        this.chambers = chambers;
    }
}

