package com.courier.models;

public class StandardParcel extends Parcel {

    public StandardParcel(String trackingId, String senderName, String receiverName, double weight) throws InvalidWeightException {
        super(trackingId, senderName, receiverName, weight);
    }

    //Method Overriding
    @Override
    public double calculateBaseCharge() {
        return 50 + (getWeight() * 15);
    }

    // Method Overriding from Interface
    @Override
    public double calculateDiscount(double amount) {
        if (amount > 200.0) {
            return amount * 0.05; // 5% discount
        }
        return 0.0;
    }
}
