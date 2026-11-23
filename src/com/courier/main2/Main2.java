package com.courier.main2;

import com.courier.models.*;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // ====================================
        // MANUALLY CREATE FILE
        // ====================================

        File file = new File("parcels.txt");

        try {

            if (file.createNewFile()) {

                System.out.println("File created: " + file.getName());

            }

        } catch (IOException e) {

            System.out.println("File creation error!");

        }

        // ====================================
        // PARCEL TRACKER OBJECT
        // ====================================

        ParcelTracker tracker = new ParcelTracker();

        int idCounter = 100;

        double totalRevenue = 0;

        while (true) {

            System.out.println("\n================================");
            System.out.println("     SpeedX Courier System");
            System.out.println("================================");

            System.out.println("1. Book New Parcel");
            System.out.println("2. View All Parcels");
            System.out.println("3. Track Parcel");
            System.out.println("4. Update Parcel Status");
            System.out.println("5. Read Parcel Database");
            System.out.println("6. View Total Revenue");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");

            try {

                int choice = Integer.parseInt(scanner.nextLine());

                // ====================================
                // 1. BOOK NEW PARCEL
                // ====================================

                if (choice == 1) {

                    System.out.print("Enter Sender Name: ");

                    String sender = scanner.nextLine();

                    System.out.print("Enter Receiver Name: ");

                    String receiver = scanner.nextLine();

                    System.out.print("Enter Weight in KG: ");

                    double weight = Double.parseDouble(scanner.nextLine());

                    System.out.println("\nSelect Parcel Type:");

                    System.out.println("1. Standard");

                    System.out.println("2. Express");

                    System.out.println("3. Fragile");

                    System.out.print("Enter Choice: ");

                    int typeChoice = Integer.parseInt(scanner.nextLine());

                    idCounter++;

                    String trackingId = "SPX-" + idCounter;

                    Parcel parcel = null;

                    // ====================================
                    // POLYMORPHISM
                    // ====================================

                    if (typeChoice == 1) {

                        parcel = new StandardParcel(trackingId, sender, receiver, weight);

                    } else if (typeChoice == 2) {

                        parcel = new ExpressParcel(trackingId, sender, receiver, weight);

                    } else if (typeChoice == 3) {

                        parcel = new FragileParcel(trackingId, sender, receiver, weight);

                    } else {

                        System.out.println("Invalid Parcel Type!");

                        continue;
                    }

                    // ====================================
                    // CHARGE CALCULATION
                    // ====================================

                    double baseCharge = parcel.calculateBaseCharge();

                    double discount = parcel.calculateDiscount(baseCharge);

                    double finalCharge = parcel.calculateTotalCharge();

                    // ====================================
                    // ADD PARCEL TO TRACKER
                    // ====================================

                    tracker.addParcel(parcel);

                    // ====================================
                    // ADD REVENUE
                    // ====================================

                    totalRevenue = totalRevenue + finalCharge;

                    // ====================================
                    // DISPLAY INVOICE
                    // ====================================

                    System.out.println("\n========== INVOICE ==========");

                    System.out.println("Tracking ID: " + parcel.getTrackingId());

                    System.out.println("Sender: " + parcel.getSenderName());

                    System.out.println("Receiver: " + parcel.getReceiverName());

                    System.out.println("Weight: " + parcel.getWeight() + " kg");

                    System.out.println("Status: " + parcel.getStatus());

                    System.out.println("Base Charge: " + baseCharge + " Taka");

                    System.out.println("Discount: " + discount + " Taka");

                    System.out.println("Final Charge: " + finalCharge + " Taka");

                    System.out.println("=============================");

                    // ====================================
                    // SAVE TO FILE
                    // ====================================

                    saveToFile(parcel, finalCharge);

                }

                // ====================================
                // 2. VIEW ALL PARCELS
                // ====================================

                else if (choice == 2) {

                    tracker.displayAllParcels();

                }

                // ====================================
                // 3. TRACK PARCEL
                // ====================================

                else if (choice == 3) {

                    System.out.print("Enter Tracking ID: ");

                    String trackingId = scanner.nextLine();

                    tracker.trackParcel(trackingId);

                }

                // ====================================
                // 4. UPDATE PARCEL STATUS
                // ====================================

                else if (choice == 4) {

                    System.out.print("Enter Tracking ID: ");

                    String trackingId = scanner.nextLine();

                    System.out.println("\nSelect New Status:");

                    System.out.println("1. In Transit");

                    System.out.println("2. Delivered");

                    System.out.print("Enter Choice: ");

                    int statusChoice = Integer.parseInt(scanner.nextLine());

                    String newStatus;

                    // Status Selection

                    if (statusChoice == 1) {

                        newStatus = "In Transit";

                    } else if (statusChoice == 2) {

                        newStatus = "Delivered";

                    } else {

                        System.out.println("Invalid Status Choice!");

                        continue;
                    }

                    // Update Status

                    tracker.updateStatus(trackingId, newStatus);

                }

                // ====================================
                // 5. READ PARCEL DATABASE
                // ====================================

                else if (choice == 5) {

                    readFromFile();

                }

                // ====================================
                // 6. VIEW TOTAL REVENUE
                // ====================================

                else if (choice == 6) {

                    System.out.println("\nTotal Revenue: " + totalRevenue);

                }

                // ====================================
                // 7. EXIT
                // ====================================

                else if (choice == 7) {

                    System.out.println("\nThank you for using SpeedX!");

                    break;

                }

                // ====================================
                // INVALID MENU
                // ====================================

                else {

                    System.out.println("Invalid Menu Choice!");

                }

            }

            // ====================================
            // INVALID WEIGHT EXCEPTION
            // ====================================

            catch (InvalidWeightException e) {

                System.out.println("\nWeight Error: " + e.getMessage());

            }

            // ====================================
            // NUMBER FORMAT ERROR
            // ====================================

            catch (NumberFormatException e) {

                System.out.println("\nPlease enter valid numeric values!");

            }

            // ====================================
            // OTHER ERROR
            // ====================================

            catch (Exception e) {

                System.out.println("\nUnexpected Error: " + e.getMessage());

            }

        }

        scanner.close();

    }

    // ====================================
    // SAVE PARCEL TO FILE
    // ====================================

    private static void saveToFile(Parcel parcel, double finalCharge) {

        try {

            FileWriter writer = new FileWriter("parcels.txt", true);

            writer.write(

                    parcel.getTrackingId() + "," +

                            parcel.getSenderName() + "," +

                            parcel.getReceiverName() + "," +

                            parcel.getWeight() + "," +

                            parcel.getStatus() + "," +

                            finalCharge + "\n"

            );

            writer.close();

            System.out.println("Parcel saved to file!");

        } catch (IOException e) {

            System.out.println("File Writing Error!");

        }

    }

    // ====================================
    // READ PARCEL DATABASE
    // ====================================

    private static void readFromFile() {

        try {

            // Open existing file

            File file = new File("parcels.txt");

            // Scanner reads from file

            Scanner fileScanner = new Scanner(file);

            System.out.println("\n--- Parcel Database ---");

            // Read line by line

            while (fileScanner.hasNextLine()) {

                String line = fileScanner.nextLine();

                // Split data using comma

                String[] data = line.split(",");

                System.out.println("Tracking ID: " + data[0]);

                System.out.println("Sender: " + data[1]);

                System.out.println("Receiver: " + data[2]);

                System.out.println("Weight: " + data[3] + " kg");

                System.out.println("Status: " + data[4]);

                System.out.println("Charge: " + data[5]);

                System.out.println("-----------------------");

            }

            fileScanner.close();

        } catch (IOException e) {

            System.out.println("File Reading Error!");

        }

    }
}
