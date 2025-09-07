package com.itstore.kachuaconnect.ModelClasses;

public class ParlorModel {
    private String parlorName;
    private String parlorAddress;
    private String parlorServices;
    private String parlorContact;

    public ParlorModel() {
        // Empty constructor for Firestore
    }

    public ParlorModel(String parlorName, String parlorAddress, String parlorServices, String parlorContact) {
        this.parlorName = parlorName;
        this.parlorAddress = parlorAddress;
        this.parlorServices = parlorServices;
        this.parlorContact = parlorContact;
    }


    public String getParlorName() {
        return parlorName;
    }

    public void setParlorName(String parlorName) {
        this.parlorName = parlorName;
    }

    public String getParlorAddress() {
        return parlorAddress;
    }

    public void setParlorAddress(String parlorAddress) {
        this.parlorAddress = parlorAddress;
    }

    public String getParlorServices() {
        return parlorServices;
    }

    public void setParlorServices(String parlorServices) {
        this.parlorServices = parlorServices;
    }

    public String getParlorContact() {
        return parlorContact;
    }

    public void setParlorContact(String parlorContact) {
        this.parlorContact = parlorContact;
    }
}

