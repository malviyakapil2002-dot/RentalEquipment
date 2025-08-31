package com.controller;

import java.sql.SQLException;
import java.util.Scanner;

import com.model.User;
import com.service.UserService;

public class MainController {

    public static void main(String[] args) throws SQLException {
        Scanner sc = new Scanner(System.in);
        UserService userService = new UserService();
        User loggedInUser = null;

        while (true) {
            System.out.println("\n====================================");
            System.out.println("     KrishiRent Booking System    ");
            System.out.println("====================================");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    User user = new User();

                    System.out.print("Enter Name: ");
                    user.setName(sc.nextLine());

                    //Role selection with switch-case
                    System.out.println("\nSelect Your Role:");
                    System.out.println("1. Equipment Owner (Can add/manage equipment)");
                    System.out.println("2. Equipment Renter (Can browse & book equipment)");
                    System.out.println("3. Admin (Manage entire system)");
                    System.out.print("Enter your choice: ");
                    int roleChoice = sc.nextInt();
                    sc.nextLine(); 

                    String role = "";
                    switch (roleChoice) {
                        case 1:
                            role = "farmer1"; 
                            break;
                        case 2:
                            role = "farmer2";
                            break;
                        case 3:
                            role = "admin";
                            break;
                        default:
                            System.out.println("❌ Invalid role choice. Registration cancelled.");
                            continue; 
                    }
                    user.setRole(role);

                    System.out.print("Enter Contact: ");
                    user.setContact(sc.nextLine());

                    System.out.print("Enter Email: ");
                    user.setEmail(sc.nextLine());

                    System.out.print("Enter Username: ");
                    user.setUsername(sc.nextLine());

                    System.out.print("Enter Password: ");
                    user.setPassword(sc.nextLine());

                    // Duplicate check before registration
                    if (userService.registerUser(user)) {
                        System.out.println(" Registration successful. You can now login.");
                    } else {
                        System.out.println(" User already registered with this username or email.");
                    }
                    break;

                case 2:
                    System.out.println("\n------ 🔑 Login ------");
                    System.out.print("Enter Username: ");
                    String username = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String password = sc.nextLine();

                    loggedInUser = userService.login(username, password);

                    if (loggedInUser != null) {
                        System.out.println("✅ Login successful. Welcome, " 
                                           + loggedInUser.getName() + " (" + loggedInUser.getRole() + ")");

                        String userRole = loggedInUser.getRole();

                        if (userRole.equalsIgnoreCase("admin")) {
                            AdminController.main(null);
                        } else if (userRole.equalsIgnoreCase("farmer1")) {
                            EquipmentController.showOwnerMenu(sc, loggedInUser);
                        } else if (userRole.equalsIgnoreCase("farmer2")) {
                            BookingController.showRenterMenu(sc, loggedInUser);
                        } else {
                            System.out.println(" Unknown role. Access denied.");
                        }
                    } else {
                        System.out.println(" Invalid username or password.");
                    }
                    break;

                case 3:
                    System.out.println(" Exiting. Thank you!");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println(" Invalid choice. Try again.");
            }
        }
    }
}
