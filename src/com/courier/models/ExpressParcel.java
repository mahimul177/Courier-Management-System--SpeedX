package com.courier.models;

public class ExpressParcel extends Parcel {

    public ExpressParcel(String trackingId, String senderName, String receiverName, double weight) throws InvalidWeightException {
        super(trackingId, senderName, receiverName, weight);
    }

    // Method Overriding
    @Override
    public double calculateBaseCharge() {
        return 100.0 + (getWeight() * 30.0); // Higher rate for fast delivery
    }

    // Method Overriding from Interface
    @Override
    public double calculateDiscount(double amount) {
        if (amount > 300.0) {
            return amount * 0.10; // 10% discount
        }
        return 0.0;
    }
}