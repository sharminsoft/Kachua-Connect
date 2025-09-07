package com.itstore.kachuaconnect.ModelClasses;

public class WorkerModel {
    private String workerName;
    private String workerOccupation;
    private String workerAddress;
    private String aboutWorker;
    private String contactWorker;
    private String workerImageUrl;

    // Empty constructor (required for Firestore)
    public WorkerModel() {}

    // Getters and setters
    public String getWorkerName() {
        return workerName;
    }

    public void setWorkerName(String workerName) {
        this.workerName = workerName;
    }

    public String getWorkerOccupation() {
        return workerOccupation;
    }

    public void setWorkerOccupation(String workerOccupation) {
        this.workerOccupation = workerOccupation;
    }

    public String getWorkerAddress() {
        return workerAddress;
    }

    public void setWorkerAddress(String workerAddress) {
        this.workerAddress = workerAddress;
    }

    public String getAboutWorker() {
        return aboutWorker;
    }

    public void setAboutWorker(String aboutWorker) {
        this.aboutWorker = aboutWorker;
    }

    public String getContactWorker() {
        return contactWorker;
    }

    public void setContactWorker(String contactWorker) {
        this.contactWorker = contactWorker;
    }

    public String getWorkerImageUrl() {
        return workerImageUrl;
    }

    public void setWorkerImageUrl(String workerImageUrl) {
        this.workerImageUrl = workerImageUrl;
    }
}

