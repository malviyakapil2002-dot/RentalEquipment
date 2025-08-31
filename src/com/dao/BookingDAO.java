package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.model.Booking;
import com.model.Equipment;

public class BookingDAO {
    private final String URL = "jdbc:mysql://localhost:3306/FirstJavaProject";
    private final String USER = "root";
    private final String PASS = "Kapil310423@";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    //  Add a new booking
    public boolean addBooking(Booking bk) throws SQLException {
        Connection con = getConnection();

        String sql = "INSERT INTO bookings (equipment_id, renter_id, booking_date, start_date, end_date, status, total_cost) VALUES (?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, bk.getEquipmentId());
        ps.setInt(2, bk.getRenterId());
        ps.setDate(3, java.sql.Date.valueOf(bk.getBookingDate()));
        ps.setDate(4, java.sql.Date.valueOf(bk.getStartDate()));
        ps.setDate(5, java.sql.Date.valueOf(bk.getEndDate()));
        ps.setString(6, bk.getStatus());
        ps.setDouble(7, bk.getTotalCost());

        ps.executeUpdate();
        con.close();
        return true;
    }

    //  Get all bookings
    public List<Booking> getAllBookings() throws SQLException {
        List<Booking> bookings = new ArrayList<>();
        Connection con = getConnection();

        String query = "SELECT * FROM bookings";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            Booking bk = new Booking();
            bk.setBookingId(rs.getInt("booking_id"));
            bk.setEquipmentId(rs.getInt("equipment_id"));
            bk.setRenterId(rs.getInt("renter_id"));
            bk.setBookingDate(rs.getDate("booking_date").toLocalDate());
            bk.setStartDate(rs.getDate("start_date").toLocalDate());
            bk.setEndDate(rs.getDate("end_date").toLocalDate());
            bk.setStatus(rs.getString("status"));
            bk.setTotalCost(rs.getDouble("total_cost"));
            bookings.add(bk);
        }

        con.close();
        return bookings;
    }

    //  Get bookings by renter ID
    public List<Booking> getBookingsByRenter(int renterId) throws SQLException {
        List<Booking> bookings = new ArrayList<>();
        Connection con = getConnection();

        String query = "SELECT * FROM bookings WHERE renter_id = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, renterId);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Booking bk = new Booking();
            bk.setBookingId(rs.getInt("booking_id"));
            bk.setEquipmentId(rs.getInt("equipment_id"));
            bk.setRenterId(rs.getInt("renter_id"));
            bk.setBookingDate(rs.getDate("booking_date").toLocalDate());
            bk.setStartDate(rs.getDate("start_date").toLocalDate());
            bk.setEndDate(rs.getDate("end_date").toLocalDate());
            bk.setStatus(rs.getString("status"));
            bk.setTotalCost(rs.getDouble("total_cost"));
            bookings.add(bk);
        }

        con.close();
        return bookings;
    }

    //  Mark equipment unavailable after booking
    public void markEquipmentAsUnavailable(int equipmentId) throws SQLException {
        Connection con = getConnection();
        String sql = "UPDATE equipment SET is_available = false WHERE equipment_id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, equipmentId);
        ps.executeUpdate();
        con.close();
    }

    //  Check availability
    public boolean isEquipmentAvailable(int equipmentId) throws SQLException {
        Connection con = getConnection();
        String sql = "SELECT is_available FROM equipment WHERE equipment_id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, equipmentId);
        ResultSet rs = ps.executeQuery();
        boolean available = false;
        if (rs.next()) {
            available = rs.getBoolean("is_available");
        }
        con.close();
        return available;
    }
    
    //Cancel a booking 
    public boolean cancelBooking(int bookingId, int renterId) throws SQLException {
        String sql = "UPDATE bookings SET status = 'cancelled' WHERE booking_id = ? AND renter_id = ? AND status != 'cancelled'";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, bookingId);
            ps.setInt(2, renterId);
            return ps.executeUpdate() > 0;
        }
    }


}
