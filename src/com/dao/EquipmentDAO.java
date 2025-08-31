package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.model.Equipment;

public class EquipmentDAO {

    private final String URL = "jdbc:mysql://localhost:3306/FirstJavaProject";
    private final String USER = "root";
    private final String PASS = "Kapil310423@";

    
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    //  Add new equipment
    public void addEquipment(Equipment eq) throws SQLException {
        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = getConnection();

           
            System.out.println(" DEBUG INSERT VALUES:");
            System.out.println("Owner ID: " + eq.getOwnerId());
            System.out.println("Name: " + eq.getName());
            System.out.println("Description: " + eq.getDescription());
            System.out.println("Per Hour Cost: " + eq.getPerHourCost());
            System.out.println("Per Day Cost: " + eq.getPerDayCost());
            System.out.println("Is Available: " + eq.isAvailable());

            String sql = "INSERT INTO equipment(owner_id, name, description, per_hour_cost, per_day_cost, is_available) "
                       + "VALUES (?, ?, ?, ?, ?, ?)";
            ps = con.prepareStatement(sql);

            ps.setInt(1, eq.getOwnerId());
            ps.setString(2, eq.getName());
            ps.setString(3, eq.getDescription());
            ps.setDouble(4, eq.getPerHourCost());
            ps.setDouble(5, eq.getPerDayCost());
            ps.setBoolean(6, eq.isAvailable());

            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println(" Failed to add equipment: " + e.getMessage());
            throw e; 
        } finally {
            if (ps != null) ps.close();
            if (con != null) con.close();
        }
    }

    // Get all available equipment
    public List<Equipment> getAllEquipment() throws SQLException {
        List<Equipment> list = new ArrayList<>();
        Connection con = getConnection();
        String query = "SELECT * FROM equipment WHERE is_available = true";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            Equipment eq = new Equipment();
            eq.setEquipmentId(rs.getInt("equipment_id"));
            eq.setOwnerId(rs.getInt("owner_id"));
            eq.setName(rs.getString("name"));
            eq.setDescription(rs.getString("description"));
            eq.setPerHourCost(rs.getDouble("per_hour_cost"));
            eq.setPerDayCost(rs.getDouble("per_day_cost"));
            eq.setAvailable(rs.getBoolean("is_available"));
            list.add(eq);
        }

        con.close();
        return list;
    }

    //  Get cost of a particular equipment by ID
    public double getCostById(int equipmentId) throws SQLException {
        double cost = 0.0;
        Connection conn = getConnection();
        String query = "SELECT per_day_cost FROM equipment WHERE equipment_id = ?";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setInt(1, equipmentId);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            cost = rs.getDouble("per_day_cost");
        }

        conn.close();
        return cost;
    }

    //  Get all equipment by owner_id (for farmer1)
    public List<Equipment> getEquipmentByOwner(int ownerId) throws SQLException {
        List<Equipment> list = new ArrayList<>();
        Connection con = getConnection();
        String query = "SELECT * FROM equipment WHERE owner_id = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, ownerId);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Equipment eq = new Equipment();
            eq.setEquipmentId(rs.getInt("equipment_id"));
            eq.setOwnerId(rs.getInt("owner_id"));
            eq.setName(rs.getString("name"));
            eq.setDescription(rs.getString("description"));
            eq.setPerHourCost(rs.getDouble("per_hour_cost"));
            eq.setPerDayCost(rs.getDouble("per_day_cost"));
            eq.setAvailable(rs.getBoolean("is_available"));
            list.add(eq);
        }

        con.close();
        return list;
    }
    
    // updating equipment by id
    public void updateEquipment(Equipment eq) throws SQLException {
        Connection con = getConnection();
        String sql = "UPDATE equipment SET name = ?, description = ?, per_hour_cost = ?, per_day_cost = ? WHERE equipment_id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, eq.getName());
        ps.setString(2, eq.getDescription());
        ps.setDouble(3, eq.getPerHourCost());
        ps.setDouble(4, eq.getPerDayCost());
        ps.setInt(5, eq.getEquipmentId());

        ps.executeUpdate();
        con.close();
    }
    
    // Delete equipment by id
    public void deleteEquipmentByOwner(int equipmentId, int ownerId) throws SQLException {
        Connection con = getConnection();
        String sql = "DELETE FROM equipment WHERE equipment_id = ? AND owner_id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, equipmentId);
        ps.setInt(2, ownerId);

        int rows = ps.executeUpdate();
        con.close();

        if (rows > 0) {
            System.out.println(" Equipment deleted successfully.");
        } else {
            System.out.println(" Equipment not found or not owned by you.");
        }
    }

 //  Get equipment details by equipment_id
    public Equipment getEquipmentById(int equipmentId) throws SQLException {
        Equipment eq = null;
        Connection con = getConnection();
        String sql = "SELECT * FROM equipment WHERE equipment_id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, equipmentId);

        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            eq = new Equipment();
            eq.setEquipmentId(rs.getInt("equipment_id"));
            eq.setOwnerId(rs.getInt("owner_id"));
            eq.setName(rs.getString("name"));
            eq.setDescription(rs.getString("description"));
            eq.setPerHourCost(rs.getDouble("per_hour_cost"));
            eq.setPerDayCost(rs.getDouble("per_day_cost"));
            eq.setAvailable(rs.getBoolean("is_available"));
        }

        con.close();
        return eq;
    }
    
    // Get equipment by name
    public Equipment getEquipmentByName(String name) throws SQLException {
        String sql = "SELECT * FROM equipment WHERE name = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Equipment eq = new Equipment();
                    eq.setEquipmentId(rs.getInt("equipment_id"));
                    eq.setName(rs.getString("name"));
                    eq.setPerHourCost(rs.getDouble("per_hour_cost"));
                    eq.setPerDayCost(rs.getDouble("per_day_cost"));
                    eq.setOwnerId(rs.getInt("owner_id"));
                    return eq;
                }
            }
        }
        return null;
    }
    
 // Get equipment by price range
    public List<Equipment> getEquipmentByPriceRange(double min, double max) throws SQLException {
        List<Equipment> list = new ArrayList<>();
        Connection con = getConnection();  
        String sql = "SELECT * FROM equipment WHERE per_day_cost BETWEEN ? AND ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setDouble(1, min);
        ps.setDouble(2, max);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Equipment e = new Equipment();
            e.setEquipmentId(rs.getInt("equipment_id"));
            e.setName(rs.getString("name"));
            e.setPerDayCost(rs.getDouble("per_day_cost"));
            list.add(e);
        }
        con.close();
        return list;
    }

    // Get equipment sorted by price
    public List<Equipment> getEquipmentSortedByPrice() throws SQLException {
        List<Equipment> list = new ArrayList<>();
        Connection con = getConnection();  
        String sql = "SELECT * FROM equipment ORDER BY per_day_cost ASC";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Equipment e = new Equipment();
            e.setEquipmentId(rs.getInt("equipment_id"));
            e.setName(rs.getString("name"));
            e.setPerDayCost(rs.getDouble("per_day_cost"));
            list.add(e);
        }
        con.close();
        return list;
    }

}
