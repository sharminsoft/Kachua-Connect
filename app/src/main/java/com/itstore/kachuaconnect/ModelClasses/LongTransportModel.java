package com.itstore.kachuaconnect.ModelClasses;


public class LongTransportModel {
    private String transportName;
    private String transportInfo;


    public LongTransportModel() {
    }

    public LongTransportModel(String transportName, String transportInfo) {
        this.transportName = transportName;
        this.transportInfo = transportInfo;
    }

    public String getTransportName() {
        return transportName;
    }

    public void setTransportName(String transportName) {
        this.transportName = transportName;
    }

    public String getTransportInfo() {
        return transportInfo;
    }

    public void setTransportInfo(String transportInfo) {
        this.transportInfo = transportInfo;
    }
}

