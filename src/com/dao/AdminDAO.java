package com.dao;

import java.sql.*;
import java.util.*;

import com.model.Booking;
import com.model.Equipment;
import com.model.User;

public class AdminDAO {

    private Connection conn;

    public AdminDAO() throws SQLException {
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/FirstJavaProject", "root", "Kapil310423@");
    }

    // Admin login from DB
    public boolean login(String username, String password) throws SQLException {
        String sql = "SELECT * FROM admin WHERE username = ? AND password = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, username);
        ps.setString(2, password);
        ResultSet rs = ps.executeQuery();
        return rs.next();
    }

    // View all farmers (both owners and renters)
    public List<User> getAllFarmers() throws SQLException {
        List<User> list = new ArrayList<>();
        String sql = "SELECT * FROM users WHERE role IN ('farmer1', 'farmer2')";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
            User user = new User();
            user.setUserId(rs.getInt("user_id"));
            user.setName(rs.getString("name"));
            user.setRole(rs.getString("role"));
            user.setContact(rs.getString("contact"));
            user.setEmail(rs.getString("email"));
            user.setUsername(rs.getString("username"));
            list.add(user);
        }
        return list;
    }

    // View all equipment
    public List<Equipment> getAllEquipment() throws SQLException {
        List<Equipment> list = new ArrayList<>();
        String sql = "SELECT * FROM equipment";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
            Equipment eq = new Equipment();
            eq.setEquipmentId(rs.getInt("equipment_id"));
            eq.setOwnerId(rs.getInt("owner_id"));
            eq.setName(rs.getString("name"));
            eq.setDescription(rs.getString("description"));
            eq.setPerHourCost(rs.getDouble("per_hour_cost"));
            eq.setPerDayCost(rs.getDouble("per_day_cost"));
            eq.setAvailable(rs.getBoolean("available"));
            list.add(eq);
        }
        return list;
    }

    //  View all bookings
    public List<Booking> getAllBookings() throws SQLException {
        List<Booking> list = new ArrayList<>();
        String sql = "SELECT * FROM bookings";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
            Booking b = new Booking();
            b.setBookingId(rs.getInt("booking_id"));
            b.setEquipmentId(rs.getInt("equipment_id"));
            b.setRenterId(rs.getInt("renter_id"));
            b.setBookingDate(rs.getDate("booking_date").toLocalDate());
            b.setStartDate(rs.getDate("start_date").toLocalDate());
            b.setEndDate(rs.getDate("end_date").toLocalDate());
            b.setTotalCost(rs.getDouble("total_cost"));
            b.setStatus(rs.getString("status"));
            list.add(b);
        }
        return list;
    }

    // Delete equipment by ID
    public boolean deleteEquipment(int equipmentId) throws SQLException {
        String sql = "DELETE FROM equipment WHERE equipment_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, equipmentId);
        return ps.executeUpdate() > 0;
    }

    // Delete booking by ID
    public boolean deleteBooking(int bookingId) throws SQLException {
        String sql = "DELETE FROM bookings WHERE booking_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, bookingId);
        return ps.executeUpdate() > 0;
    }
}
