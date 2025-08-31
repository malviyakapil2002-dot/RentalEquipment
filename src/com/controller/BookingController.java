package com.controller;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

import com.model.Booking;
import com.model.Equipment;
import com.model.User;
import com.service.BookingService;

public class BookingController {

    public static void showRenterMenu(Scanner sc, User loggedInUser) {
        BookingService service = new BookingService();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        while (true) {
            System.out.println("\n------ Renter Menu ------");
            System.out.println("1. Book Equipment by ID");
            System.out.println("2. Book Equipment by Name");
            System.out.println("3. View My Bookings");
            System.out.println("4. Cancel My Booking");
            System.out.println("5. View Equipment by Price Range");
            System.out.println("6. Sort Equipment by Price");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int ch = -1;
            try {
                ch = sc.nextInt();
                sc.nextLine();
            } catch (Exception e) {
                System.out.println(" Please enter a valid number.");
                sc.nextLine();
                continue;
            }

            switch (ch) {

                // Book Equipment by ID
                case 1:
                    try {
                        Booking bk = new Booking();
                        System.out.print("Enter Equipment ID: ");
                        int eqId = sc.nextInt();
                        sc.nextLine();
                        bk.setEquipmentId(eqId);
                        bk.setRenterId(loggedInUser.getUserId());

                        System.out.print("Enter Booking Date (yyyy-MM-dd): ");
                        LocalDate bookingDate = LocalDate.parse(sc.nextLine(), formatter);
                        bk.setBookingDate(bookingDate);

                        System.out.print("Enter Start Date (yyyy-MM-dd): ");
                        LocalDate startDate = LocalDate.parse(sc.nextLine(), formatter);
                        bk.setStartDate(startDate);

                        System.out.print("Enter End Date (yyyy-MM-dd): ");
                        LocalDate endDate = LocalDate.parse(sc.nextLine(), formatter);
                        bk.setEndDate(endDate);

                        Equipment eq = service.getEquipmentById(eqId);
                        if (eq == null) {
                            System.out.println(" Equipment not found.");
                            break;
                        }

                        long days = java.time.temporal.ChronoUnit.DAYS.between(startDate, endDate.plusDays(1));
                        double totalCost = days * eq.getPerDayCost();
                        bk.setTotalCost(totalCost);
                        bk.setStatus("pending");

                        if (service.createBooking(bk)) {
                            System.out.println(" Booking successful. Total Cost: ₹" + totalCost);
                        } else {
                            System.out.println(" Booking failed.");
                        }

                    } catch (Exception e) {
                        System.out.println(" Invalid input. Try again.");
                        sc.nextLine();
                    }
                    break;

                // Book Equipment by Name
                case 2:
                    try {
                        System.out.print("Enter Equipment Name: ");
                        String eqName = sc.nextLine();

                        Equipment eq = service.getEquipmentByName(eqName);
                        if (eq == null) {
                            System.out.println(" Equipment not found.");
                            break;
                        }

                        System.out.println(" Found: " + eq.getName() + " (ID: " + eq.getEquipmentId() + ")");
                        Booking bk = new Booking();
                        bk.setEquipmentId(eq.getEquipmentId());
                        bk.setRenterId(loggedInUser.getUserId());

                        System.out.print("Enter Booking Date (yyyy-MM-dd): ");
                        LocalDate bookingDate = LocalDate.parse(sc.nextLine(), formatter);
                        bk.setBookingDate(bookingDate);

                        System.out.print("Enter Start Date (yyyy-MM-dd): ");
                        LocalDate startDate = LocalDate.parse(sc.nextLine(), formatter);
                        bk.setStartDate(startDate);

                        System.out.print("Enter End Date (yyyy-MM-dd): ");
                        LocalDate endDate = LocalDate.parse(sc.nextLine(), formatter);
                        bk.setEndDate(endDate);

                        long days = java.time.temporal.ChronoUnit.DAYS.between(startDate, endDate.plusDays(1));
                        double totalCost = days * eq.getPerDayCost();
                        bk.setTotalCost(totalCost);
                        bk.setStatus("pending");

                        if (service.createBooking(bk)) {
                            System.out.println(" Booking successful. Total Cost: ₹" + totalCost);
                        } else {
                            System.out.println(" Booking failed.");
                        }

                    } catch (Exception e) {
                        System.out.println(" Invalid input. Try again.");
                        sc.nextLine();
                    }
                    break;

                // View My Bookings
                case 3:
                    try {
                        List<Booking> list = service.getBookingsByRenter(loggedInUser.getUserId());
                        if (list.isEmpty()) {
                            System.out.println(" No bookings found.");
                        } else {
                            for (Booking b : list) {
                                System.out.println("Booking ID: " + b.getBookingId());
                                System.out.println("Equipment ID: " + b.getEquipmentId());
                                System.out.println("Booking Date: " + b.getBookingDate());
                                System.out.println("Start Date: " + b.getStartDate());
                                System.out.println("End Date: " + b.getEndDate());
                                System.out.println("Total Cost: ₹" + b.getTotalCost());
                                System.out.println("Status: " + b.getStatus());
                                System.out.println("------------------");
                            }
                        }
                    } catch (Exception e) {
                        System.out.println(" Error fetching bookings.");
                    }
                    break;

                // Cancel Booking
                case 4:
                    try {
                        System.out.print("Enter Booking ID to Cancel: ");
                        int bId = sc.nextInt();
                        sc.nextLine();
                        if (service.cancelBooking(bId, loggedInUser.getUserId())) {
                            System.out.println(" Booking cancelled.");
                        } else {
                            System.out.println(" Booking not found or already cancelled.");
                        }
                    } catch (Exception e) {
                        System.out.println(" Error cancelling booking.");
                        sc.nextLine();
                    }
                    break;

                // View Equipment by Price Range
                case 5:
                    try {
                        System.out.print("Enter Min Price: ");
                        double min = sc.nextDouble();
                        System.out.print("Enter Max Price: ");
                        double max = sc.nextDouble();
                        sc.nextLine();

                        List<Equipment> eqList = service.getEquipmentByPriceRange(min, max);
                        if (eqList.isEmpty()) {
                            System.out.println("No equipment found in this range.");
                        } else {
                            for (Equipment e : eqList) {
                                System.out.println("ID: " + e.getEquipmentId() + " Name: " + e.getName() +
                                        " Per Day: ₹" + e.getPerDayCost());
                            }
                        }
                    } catch (Exception e) {
                        System.out.println(" Invalid input.");
                        sc.nextLine();
                    }
                    break;

                // Sort Equipment by Price
                case 6:
                    try {
                        List<Equipment> sorted = service.getEquipmentSortedByPrice();
                        if (sorted.isEmpty()) {
                            System.out.println("No equipment found.");
                        } else {
                            for (Equipment e : sorted) {
                                System.out.println("ID: " + e.getEquipmentId() + " Name: " + e.getName() +
                                        " Per Day: ₹" + e.getPerDayCost());
                            }
                        }
                    } catch (Exception e) {
                        System.out.println(" Error fetching sorted equipment.");
                    }
                    break;

                // Exit
                case 7:
                    System.out.println(" Logging out...");
                    return;

                default:
                    System.out.println(" Invalid choice.");
            }
        }
    }
}
