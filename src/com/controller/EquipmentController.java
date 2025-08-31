package com.controller;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import com.model.Equipment;
import com.model.User;
import com.service.EquipmentService;

public class EquipmentController {

    public static void showOwnerMenu(Scanner sc, User loggedInUser) throws SQLException {
        EquipmentService service = new EquipmentService();

        while (true) {
            System.out.println("\n---- Equipment Owner Menu ----");
            System.out.println("1. Add Equipment");
            System.out.println("2. View My Equipment");
            System.out.println("3.Update equipment by id");
            System.out.println("4.Deleting equipment by id");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            String input = sc.nextLine();
            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid choice. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Equipment Name: ");
                        String name = sc.nextLine();

                        System.out.print("Description: ");
                        String description = sc.nextLine();

                        System.out.print("Per Hour Cost (₹): ");
                        double perHourCost = Double.parseDouble(sc.nextLine());

                        System.out.print("Per Day Cost (₹): ");
                        double perDayCost = Double.parseDouble(sc.nextLine());

                        Equipment eq = new Equipment(
                            loggedInUser.getUserId(),
                            name,
                            description,
                            perHourCost,
                            perDayCost
                        );
                        eq.setAvailable(true);
                        System.out.println("🔍 DEBUG: Adding equipment for owner_id = " + loggedInUser.getUserId());

                        service.addEquipment(eq);
                        System.out.println("✅ Equipment added successfully!");
                    } catch (NumberFormatException e) {
                        System.out.println("❌ Please enter valid numeric values for cost.");
                    } catch (SQLException e) {
                        System.out.println("❌ Failed to add equipment: " + e.getMessage());
                    }
                    break;

                case 2:
                    try {
                        List<Equipment> list = service.getEquipmentByOwner(loggedInUser.getUserId());

                        if (list != null && !list.isEmpty()) {
                            System.out.println("\n📦 Your Equipment:");
                            for (Equipment e : list) {
                                System.out.println("ID: " + e.getEquipmentId()
                                        + ", Name: " + e.getName()
                                        + ", ₹/hr: " + e.getPerHourCost()
                                        + ", ₹/day: " + e.getPerDayCost()
                                        + ", Available: " + (e.isAvailable() ? "Yes" : "No"));
                            }
                        } else {
                            System.out.println("⚠️ You have not added any equipment yet.");
                        }
                    } catch (SQLException e) {
                        System.out.println("⚠️ Error fetching equipment list: " + e.getMessage());
                    }
                    break;

                case 3:
                	System.out.print("Enter Equipment ID to update: ");
                	int id = sc.nextInt();
                	sc.nextLine();

                	System.out.print("Enter New Name: ");
                	String name = sc.nextLine();

                	System.out.print("Enter New Description: ");
                	String desc = sc.nextLine();

                	System.out.print("Enter New Per Hour Cost: ");
                	double ph = sc.nextDouble();

                	System.out.print("Enter New Per Day Cost: ");
                	double pd = sc.nextDouble();

                	Equipment eq = new Equipment();
                	eq.setEquipmentId(id);
                	eq.setName(name);
                	eq.setDescription(desc);
                	eq.setPerHourCost(ph);
                	eq.setPerDayCost(pd);

                	service.updateEquipment(eq);
                	System.out.println("Equipment updated (void return type, no check for success).");
                	break;
                case 4:
                	System.out.print("Enter Equipment ID to delete: ");
                	int equipmentId = sc.nextInt();

                	
                	service.deleteEquipmentByOwner(equipmentId, loggedInUser.getUserId());

                case 5:
                    System.out.println(" Logging out from Owner Menu...");
                    return;

                default:
                    System.out.println(" Invalid choice. Try again.");
            }
        }
    }
}
