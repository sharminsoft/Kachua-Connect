package com.itstore.kachuaconnect.ModelClasses;

public class EducationalInstitutionModel {

    private String name;
    private String type;
    private String description;
    private String contact;
    private String imageUrl;


    public EducationalInstitutionModel() {
    }

    public EducationalInstitutionModel(String name, String type, String description, String contact, String imageUrl) {
        this.name = name;
        this.type = type;
        this.description = description;
        this.contact = contact;
        this.imageUrl = imageUrl;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
