package com.itstore.kachuaconnect.ModelClasses;

public class BloodSonggothonModel {
    private String name;
    private String area;
    private String contact1;
    private String contact2;
    private String contact3;

    public BloodSonggothonModel() {
        // Default constructor required for Firestore
    }

    public BloodSonggothonModel(String name, String area, String contact1, String contact2, String contact3) {
        this.name = name;
        this.area = area;
        this.contact1 = contact1;
        this.contact2 = contact2;
        this.contact3 = contact3;
    }

    public String getName() {
        return name;
    }

    public String getArea() {
        return area;
    }

    public String getContact1() {
        return contact1;
    }

    public String getContact2() {
        return contact2;
    }

    public String getContact3() {
        return contact3;
    }
}

