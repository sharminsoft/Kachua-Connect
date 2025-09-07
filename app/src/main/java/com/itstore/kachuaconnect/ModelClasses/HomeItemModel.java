package com.itstore.kachuaconnect.ModelClasses;

public class HomeItemModel {
    private String itemName;
    private String itemIconLink;

    // Constructor
    public HomeItemModel(String itemName, String itemIconLink) {
        this.itemName = itemName;
        this.itemIconLink = itemIconLink;
    }

    // Empty Constructor (Required for Firestore)
    public HomeItemModel() {}

    // Getters and Setters
    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getItemIconLink() {
        return itemIconLink;
    }

    public void setItemIconLink(String itemIconLink) {
        this.itemIconLink = itemIconLink;
    }
}

