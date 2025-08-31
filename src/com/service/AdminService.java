package com.service;

import java.sql.SQLException;
import java.util.List;

import com.dao.AdminDAO;
import com.model.Booking;
import com.model.Equipment;
import com.model.User;

public class AdminService {

    private AdminDAO adminDao;

    public AdminService() throws SQLException {
        adminDao = new AdminDAO();
    }

    //Admin login
    public boolean login(String username, String password) throws SQLException {
        return adminDao.login(username, password);
    }

    //View all farmers (owners and renters)
    public List<User> getAllFarmers() throws SQLException {
        return adminDao.getAllFarmers();
    }

    // View all equipment
    public List<Equipment> getAllEquipment() throws SQLException {
        return adminDao.getAllEquipment();
    }

    // View all bookings
    public List<Booking> getAllBookings() throws SQLException {
        return adminDao.getAllBookings();
    }

    //Delete equipment
    public boolean deleteEquipment(int equipmentId) throws SQLException {
        return adminDao.deleteEquipment(equipmentId);
    }

    //Delete booking
    public boolean deleteBooking(int bookingId) throws SQLException {
        return adminDao.deleteBooking(bookingId);
    }
}
