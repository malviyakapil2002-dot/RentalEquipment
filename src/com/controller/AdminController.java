package com.controller;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import com.model.Booking;
import com.model.Equipment;
import com.model.User;
import com.service.AdminService;

public class AdminController {

	public static void main(String[] args) throws SQLException {

		Scanner sc = new Scanner(System.in);
		AdminService service = new AdminService();

		System.out.println("Admin Login");
		System.out.print("Enter Username: ");
		String uname = sc.nextLine();
		System.out.print("Enter Password: ");
		String pass = sc.nextLine();

		boolean login = service.login(uname, pass);
		if (!login) {
			System.out.println("Wrong username or password.");
			return;
		}

		while (true) {
			System.out.println("\nAdmin Menu");
			System.out.println("1. View All Farmers");
			System.out.println("2. View All Equipment");
			System.out.println("3. View All Bookings");
			System.out.println("4. Delete Equipment");
			System.out.println("5. Delete Booking");
			System.out.println("6. Exit");
			System.out.print("Enter choice: ");
			int ch = Integer.parseInt(sc.nextLine());

			switch (ch) {
			case 1:
				List<User> farmers = service.getAllFarmers();
				if (farmers.isEmpty()) {
					System.out.println("No farmers found.");
				} else {
					for (User u : farmers) {
						System.out.println("ID: " + u.getUserId() + " Name: " + u.getName() + " Role: " + u.getRole()
								+ " Contact: " + u.getContact() + " Email: " + u.getEmail());
					}
				}
				break;

			case 2:
				List<Equipment> eqList = service.getAllEquipment();
				if (eqList.isEmpty()) {
					System.out.println("No equipment found.");
				} else {
					for (Equipment e : eqList) {
						System.out.println("ID: " + e.getEquipmentId() + " Name: " + e.getName() + " Per Hour: "
								+ e.getPerHourCost() + " Per Day: " + e.getPerDayCost() + " Owner ID: "
								+ e.getOwnerId());
					}
				}
				break;

			case 3:
				List<Booking> bookings = service.getAllBookings();
				if (bookings.isEmpty()) {
					System.out.println("No bookings found.");
				} else {
					for (Booking b : bookings) {
						System.out.println("Booking ID: " + b.getBookingId() + " Equipment ID: " + b.getEquipmentId()
								+ " Renter ID: " + b.getRenterId() + " Start: " + b.getStartDate() + " End: "
								+ b.getEndDate() + " Total: " + b.getTotalCost() + " Status: " + b.getStatus());
					}
				}
				break;

			case 4:
				System.out.print("Enter Equipment ID to delete: ");
				int eqId = Integer.parseInt(sc.nextLine());
				boolean eqDeleted = service.deleteEquipment(eqId);
				if (eqDeleted) {
					System.out.println("Equipment deleted.");
				} else {
					System.out.println("Delete failed. Check ID.");
				}
				break;

			case 5:
				System.out.print("Enter Booking ID to delete: ");
				int bookingId = Integer.parseInt(sc.nextLine());
				boolean bookingDeleted = service.deleteBooking(bookingId);
				if (bookingDeleted) {
					System.out.println("Booking deleted.");
				} else {
					System.out.println("Delete failed. Check ID.");
				}
				break;

			case 6:
				System.out.println("Exiting Admin Panel.");
				return;

			default:
				System.out.println("Invalid choice.");
			}
		}
	}
}
