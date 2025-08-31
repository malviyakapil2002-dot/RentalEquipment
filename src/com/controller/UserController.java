package com.controller;

import java.sql.SQLException;
import java.util.Scanner;

import com.model.User;
import com.service.UserService;

public class UserController {

    public static void main(String[] args) throws SQLException {
        Scanner sc = new Scanner(System.in);
        UserService service = new UserService();

        System.out.println("Welcome to  KrishiRent Booking System");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine(); 

        if (choice == 1) {
            User user = new User();

            System.out.print("Enter Name: ");
            user.setName(sc.nextLine());

            System.out.print("Enter Role (farmer1/farmer2/admin): ");
            user.setRole(sc.nextLine());

            System.out.print("Enter Contact: ");
            user.setContact(sc.nextLine());

            System.out.print("Enter Email: ");
            user.setEmail(sc.nextLine());

            System.out.print("Enter Username: ");
            user.setUsername(sc.nextLine());

            System.out.print("Enter Password: ");
            user.setPassword(sc.nextLine());

            service.registerUser(user);
            System.out.println("Registration successful!");

        } else if (choice == 2) {
            System.out.print("Enter Username: ");
            String uname = sc.nextLine();

            System.out.print("Enter Password: ");
            String pass = sc.nextLine();

            User user = service.login(uname, pass);

            if (user != null) {
                System.out.println("Login successful!");
                System.out.println("Welcome, " + user.getName() + " (" + user.getRole() + ")");
            } else {
                System.out.println("Invalid credentials.");
            }
        } else {
            System.out.println("Invalid choice.");
        }

        sc.close();
    }
}
