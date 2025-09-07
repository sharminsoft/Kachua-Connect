package com.itstore.kachuaconnect.ModelClasses;

public class DocumentWriterModel {
    private String name;
    private String address;
    private String phone;
    private String description;
    private String photoUrl;

    // Empty constructor (required for Firestore)
    public DocumentWriterModel() {}

    public DocumentWriterModel(String name, String address, String phone, String description, String photoUrl) {
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.description = description;
        this.photoUrl = photoUrl;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getPhotoUrl() { return photoUrl; }
    public void setPhotoUrl(String photoUrl) { this.photoUrl = photoUrl; }
}

