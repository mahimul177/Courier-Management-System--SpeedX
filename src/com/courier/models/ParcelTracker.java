package com.courier.models;

import java.util.ArrayList;

public class ParcelTracker {
    private ArrayList parcelList;

    public ParcelTracker() {
        parcelList = new ArrayList();
    }

    // Add Parcel
    public void addParcel(Parcel parcel) {
        parcelList.add(parcel);
    }

    // Find Parcel
    public Parcel findParcel(String trackingId) {

        for (Object obj : parcelList) {
            Parcel parcel = (Parcel) obj;
            if (parcel.getTrackingId().equalsIgnoreCase(trackingId)) {
                return parcel;
            }
        }
        return null;
    }

    // Update Status
    public void updateStatus(String trackingId, String newStatus) {

        Parcel parcel = findParcel(trackingId);
        if (parcel == null) {
            System.out.println("Parcel not found!");
            return;
        }
        parcel.setStatus(newStatus);
        System.out.println("Status updated successfully!");
    }

    // Track Parcel
    public void trackParcel(String trackingId) {

        Parcel parcel = findParcel(trackingId);
        if (parcel == null) {
            System.out.println("Parcel not found!");
            return;
        }

        System.out.println("\n----- PARCEL TRACKING -----");
        System.out.println("Tracking ID: " + parcel.getTrackingId());
        System.out.println("Sender: " + parcel.getSenderName());
        System.out.println("Receiver: " + parcel.getReceiverName());
        System.out.println("Current Status: " + parcel.getStatus());

        if (parcel.getStatus().equals("Booked")) {
            System.out.println("Your parcel has been booked.");
        } else if (parcel.getStatus().equals("In Transit")) {
            System.out.println("Your parcel is on the way.");
        } else if (parcel.getStatus().equals("Delivered")) {
            System.out.println("Your parcel has been delivered successfully.");
        }
    }

    // View All Parcels
    public void displayAllParcels() {
        if (parcelList.isEmpty()) {
            System.out.println("No parcels found!");
        } else {
            for (Object obj : parcelList) {
                Parcel parcel = (Parcel) obj;
                parcel.displayDetails();
            }
        }
    }
}
