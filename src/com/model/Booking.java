package com.model;

import java.sql.Date;
import java.time.LocalDate;

public class Booking {
    private int bookingId;
    private int equipmentId;
    private int renterId; 
    private LocalDate booking_date;
    private LocalDate startDate;
    private LocalDate endDate;
    private double total_cost; 
    private String status;

    // Default constructor
    public Booking() {
        super();
    }

    // Parameterized constructor
    public Booking(int bookingId, int equipmentId, int renterId, LocalDate booking_date, LocalDate startDate, LocalDate endDate, double total_cost, String status) {
        super();
        this.bookingId = bookingId;
        this.equipmentId = equipmentId;
        this.renterId = renterId;
        this.booking_date = booking_date;
        this.startDate = startDate;
        this.endDate = endDate;
        this.total_cost = total_cost;
        this.status = status;
    }

    // Getters and Setters
    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public int getEquipmentId() {
        return equipmentId;
    }

    public void setEquipmentId(int equipmentId) {
        this.equipmentId = equipmentId;
    }

    public int getRenterId() {
        return renterId;
    }

    public void setRenterId(int renterId) {
        this.renterId = renterId;
    }

    public LocalDate getBookingDate() {
        return booking_date;
    }

    public void setBookingDate(LocalDate localDate) {
        this.booking_date = localDate;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate localDate) {
        this.startDate = localDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate localDate) {
        this.endDate = localDate;
    }

    public double getTotalCost() {
        return total_cost;
    }

    public void setTotalCost(double total_cost) {
        this.total_cost = total_cost;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Booking [bookingId=" + bookingId + ", equipmentId=" + equipmentId + ", renterId=" + renterId
                + ", booking_date=" + booking_date + ", startDate=" + startDate + ", endDate=" + endDate
                + ", total_cost=" + total_cost + ", status=" + status + "]";
    }

	
}
