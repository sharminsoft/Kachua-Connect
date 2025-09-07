package com.itstore.kachuaconnect.ModelClasses;

public class DonarModel {
    private String donarName;
    private String bloodGroup;
    private String address;
    private String contactNumber1;
    private String contactNumber2;

    public DonarModel() {
        // Default constructor required for Firestore
    }

    public DonarModel(String donarName, String bloodGroup, String address, String contactNumber1, String contactNumber2) {
        this.donarName = donarName;
        this.bloodGroup = bloodGroup;
        this.address = address;
        this.contactNumber1 = contactNumber1;
        this.contactNumber2 = contactNumber2;
    }

    public String getDonarName() {
        return donarName;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getAddress() {
        return address;
    }

    public String getContactNumber1() {
        return contactNumber1;
    }

    public String getContactNumber2() {
        return contactNumber2;
    }
}

