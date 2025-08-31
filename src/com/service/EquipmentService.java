package com.service;

import java.sql.SQLException;
import java.util.List;

import com.dao.EquipmentDAO;
import com.model.Equipment;

public class EquipmentService {
    private EquipmentDAO dao = new EquipmentDAO();

    // Add new equipment
    public void addEquipment(Equipment eq) throws SQLException {
        dao.addEquipment(eq);
    }

    // Get all available equipment (for renter)
    public List<Equipment> getAvailableEquipment() throws SQLException {
        return dao.getAllEquipment();
    }

    // New method to get equipment owned by a specific owner
    public List<Equipment> getEquipmentByOwner(int ownerId) throws SQLException {
        return dao.getEquipmentByOwner(ownerId);
    }
    public void updateEquipment(Equipment eq) throws SQLException {
        dao.updateEquipment(eq);
    }
    
    // Delete equipment by id
    public void deleteEquipmentByOwner(int equipmentId, int ownerId) throws SQLException {
        dao.deleteEquipmentByOwner(equipmentId, ownerId);
    }


}
