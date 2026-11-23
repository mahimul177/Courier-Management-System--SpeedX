package com.courier.models;

public abstract class Parcel implements Discountable {

    private String trackingId;
    private String senderName;
    private String receiverName;
    private double weight;
    private String status;

    public Parcel(String trackingId, String senderName, String receiverName, double weight) throws InvalidWeightException {
        if (weight <= 0) {
            throw new InvalidWeightException("Weight must be greater than 0 kg");
        }
        this.trackingId = trackingId;
        this.senderName = senderName;
        this.receiverName = receiverName;
        this.weight = weight;
        this.status = "Booked";
    }

    //Getters and Setters
    public String getTrackingId() {
        return trackingId;
    }

    public String getSenderName() {
        return senderName;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public double getWeight() {
        return weight;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Abstract Method (To be Overridden by Subclasses)
    public abstract double calculateBaseCharge();

    // Custom Method Overloading - Version 1 (Standard Calculation)
    public double calculateTotalCharge() {
        double base = calculateBaseCharge();
        double discount = calculateDiscount(base);
        return base - discount;
    }

    // Custom Method Overloading - Version 2 (Calculation with Extra Distance Fee)
    public double calculateTotalCharge(double extraDistanceFee) {
        return calculateTotalCharge() + extraDistanceFee;
    }

    public void displayDetails() {
        System.out.println("Tracking ID: " + trackingId + " | Sender: " + senderName + " | Receiver: " + receiverName);
    }
}
