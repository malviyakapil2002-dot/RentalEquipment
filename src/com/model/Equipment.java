package com.model;

public class Equipment {
    private int equipmentId;
    private int ownerId;
    private String name;
    private String description;
    private double perHourCost;
    private double perDayCost;
    private boolean isAvailable;

    // ✅ Full constructor (used in controller)
    public Equipment(int ownerId, String name, String description, double perHourCost, double perDayCost) {
        this.ownerId = ownerId;
        this.name = name;
        this.description = description;
        this.perHourCost = perHourCost;
        this.perDayCost = perDayCost;
        this.isAvailable = true;  
    }

    // Default constructor (needed for ResultSet mapping)
    public Equipment() {}

    // Getters and Setters
    public int getEquipmentId() {
        return equipmentId;
    }

    public void setEquipmentId(int equipmentId) {
        this.equipmentId = equipmentId;
    }

    public int getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(int ownerId) {
        this.ownerId = ownerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPerHourCost() {
        return perHourCost;
    }

    public void setPerHourCost(double perHourCost) {
        this.perHourCost = perHourCost;
    }

    public double getPerDayCost() {
        return perDayCost;
    }

    public void setPerDayCost(double perDayCost) {
        this.perDayCost = perDayCost;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }
}
