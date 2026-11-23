package com.courier.main3;

import com.courier.models.*;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main3 {
    private static final String FILE_NAME = "parcels.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Modified: ArrayList-er bodole tomar toiri kora ParcelTracker bebohar kora hocche
        ParcelTracker tracker = new ParcelTracker();

        int idCounter = 100;
        double totalRevenue = 0.0;

        while (true) {
            System.out.println("\n==========================================");
            System.out.println("   SpeedX Courier & Invoice System");
            System.out.println("==========================================");
            System.out.println("1. Book New Parcel (Generate Invoice)");
            System.out.println("2. Track a Parcel");                            // NOTUN ADD KORA HOYESE
            System.out.println("3. Update Parcel Status");                      // NOTUN ADD KORA HOYESE
            System.out.println("4. View All Parcels (From Memory)");            // Serial 2 theke 4 e eshese
            System.out.println("5. Read Parcel Database (From Text File)");     // Serial 3 theke 5 e eshese
            System.out.println("6. View Total Revenue");                        // Serial 4 theke 6 e eshese
            System.out.println("7. Exit");
            System.out.print("Select an option (1-7): ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());           //to avoid buffer bug

                if (choice == 1) {
                    System.out.print("Enter Sender Name: ");
                    String sender = scanner.nextLine();

                    System.out.print("Enter Receiver Name: ");
                    String receiver = scanner.nextLine();

                    System.out.print("Enter Weight in KG: ");
                    double weight = Double.parseDouble(scanner.nextLine());

                    System.out.println("Select Parcel Type: 1. Standard  2. Express  3. Fragile");
                    int typeChoice = Integer.parseInt(scanner.nextLine());

                    idCounter++;
                    String trackingId = "SPX-" + idCounter;
                    Parcel parcel = null;

                    // Creating object based on type
                    if (typeChoice == 1) {
                        parcel = new StandardParcel(trackingId, sender, receiver, weight);
                    } else if (typeChoice == 2) {
                        parcel = new ExpressParcel(trackingId, sender, receiver, weight);
                    } else if (typeChoice == 3) {
                        parcel = new FragileParcel(trackingId, sender, receiver, weight);
                    } else {
                        System.out.println(" Invalid Parcel Type Selection!");
                        continue;          ////abar while loop theke cholbe
                    }

                    // Mathematical calculations & Overloaded Method call
                    double baseCharge = parcel.calculateBaseCharge();
                    double discount = parcel.calculateDiscount(baseCharge);
                    double finalCharge = parcel.calculateTotalCharge(); // Calls overloaded method

                    // Modified: ArrayList er bodole ParcelTracker-e add kora hocche
                    tracker.addParcel(parcel);
                    totalRevenue += finalCharge;

                    // Project Specific Task: Generate Invoice
                    System.out.println("\n==========================================");
                    System.out.println("               INVOICE                    ");
                    System.out.println("==========================================");
                    System.out.println("Tracking ID   : " + parcel.getTrackingId());
                    System.out.println("Sender        : " + parcel.getSenderName());
                    System.out.println("Receiver      : " + parcel.getReceiverName());
                    System.out.println("Weight        : " + parcel.getWeight() + " kg");
                    System.out.println("Base Charge   : ৳" + baseCharge);
                    System.out.println("Discount      : -৳" + discount);
                    System.out.println("Final Total   : ৳" + finalCharge);
                    System.out.println("==========================================");

                    // File I/O: Saving Data to Text File
                    saveToFile(parcel, finalCharge);

                } else if (choice == 2) {
                    // NEW: Track Parcel using ParcelTracker
                    System.out.print("Enter Tracking ID to Search: ");
                    String searchId = scanner.nextLine();
                    tracker.trackParcel(searchId);

                } else if (choice == 3) {
                    // NEW: Update Status using ParcelTracker
                    System.out.print("Enter Tracking ID: ");
                    String updateId = scanner.nextLine();
                    System.out.print("Enter New Status (e.g. In Transit, Delivered): ");
                    String newStatus = scanner.nextLine();
                    tracker.updateStatus(updateId, newStatus);

                } else if (choice == 4) {
                    // Modified: View All Parcels using ParcelTracker
                    System.out.println("\n--- All Booked Parcels ---");
                    tracker.displayAllParcels();

                } else if (choice == 5) {
                    // File I/O: Reading from Text File
                    readFromFile();

                } else if (choice == 6) {
                    // Revenue Report
                    System.out.println("\n Total Revenue Generated: ৳" + totalRevenue);

                } else if (choice == 7) {
                    System.out.println("\nThank you for using the system. Goodbye!");
                    break;
                } else {
                    System.out.println("\n Invalid menu choice!");
                }

            } catch (InvalidWeightException e) {
                // Handling Custom Exception
                System.out.println("\n Custom Exception Caught: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("\n Error: Please enter valid numeric values for weight/choices.");
            } catch (Exception e) {
                System.out.println("\n An unexpected error occurred: " + e.getMessage());
            }
        }
        scanner.close();
    }

    // File Writer Method
    private static void saveToFile(Parcel parcel, double finalCharge) {
        // Modified: added 'true' flag to append data, and added '\n' at the end for proper formatting
        try (FileWriter writer = new FileWriter(FILE_NAME, true)) {
            writer.write("Tracking Id: " + parcel.getTrackingId() +
                    "\nReceiver name: " + parcel.getReceiverName() +
                    "\nSender name: " + parcel.getSenderName() +
                    "\nWeight: " + parcel.getWeight() + " kg\n-----------------\n");
            System.out.println(" Parcel details successfully written in the file");

        } catch (IOException e) {
            System.out.println("File Writing Error: " + e.getMessage());
        }
    }

    // File Reader Method
    private static void readFromFile() {
        System.out.println("\n--- Parcel Records from " + FILE_NAME + " ---");
        try (FileReader reader = new FileReader(FILE_NAME)) {
            int reading = 0;
            while ((reading = reader.read()) != -1) {
                System.out.print((char) reading);
            }
        } catch (IOException e) {
            System.out.println("File Reading Error / File does not exist yet!");
        }
    }
}