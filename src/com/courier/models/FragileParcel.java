package com.courier.models;

public class FragileParcel extends Parcel {

    public FragileParcel(String trackingId, String senderName, String receiverName, double weight) throws InvalidWeightException {
        super(trackingId, senderName, receiverName, weight);
    }

    // Method Overriding
    @Override
    public double calculateBaseCharge() {
        double specialHandlingFee = 80.0;
        return 60.0 + (getWeight() * 20.0) + specialHandlingFee;
    }

    // Method Overriding from Interface
    @Override
    public double calculateDiscount(double amount) {
        if (amount > 500.0) {
            return amount * 0.12; // 12% discount
        }
        return 0.0;
    }
}
