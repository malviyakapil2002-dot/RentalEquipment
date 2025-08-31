package com.service;

import java.sql.SQLException;
import java.time.temporal.ChronoUnit;
import java.util.List;

import com.dao.BookingDAO;
import com.dao.EquipmentDAO;
import com.model.Booking;
import com.model.Equipment;

public class BookingService {

    BookingDAO dao = new BookingDAO();
    EquipmentDAO equipmentDAO = new EquipmentDAO();

    // Add a new booking with cost calculation
    public boolean createBooking(Booking bk) throws SQLException {
        double perDayCost = equipmentDAO.getCostById(bk.getEquipmentId());
        long days = ChronoUnit.DAYS.between(bk.getStartDate(), bk.getEndDate()) + 1;
        double totalCost = perDayCost * days;
        bk.setTotalCost(totalCost);
        return dao.addBooking(bk);
    }

    // Get all bookings
    public List<Booking> getAllBookings() throws SQLException {
        return dao.getAllBookings();
    }

    // Get bookings for a specific renter
    public List<Booking> getBookingsByRenter(int renterId) throws SQLException {
        return dao.getBookingsByRenter(renterId);
    }
    public Equipment getEquipmentById(int equipmentId) throws SQLException {
        return equipmentDAO.getEquipmentById(equipmentId);
    }
    public Equipment getEquipmentByName(String name) throws SQLException {
        return equipmentDAO.getEquipmentByName(name);
    }
    public boolean cancelBooking(int bookingId, int renterId) throws SQLException {
        return dao.cancelBooking(bookingId, renterId); 
    }
    public List<Equipment> getEquipmentByPriceRange(double min, double max) throws SQLException {
        return equipmentDAO.getEquipmentByPriceRange(min, max);
    }

    //Get equipment sorted by price
    public List<Equipment> getEquipmentSortedByPrice() throws SQLException {
        return equipmentDAO.getEquipmentSortedByPrice();
    }


}
