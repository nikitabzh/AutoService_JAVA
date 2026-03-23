package com.autoservice.model;

public class Vehicle {
    private int id;
    private int ownerId;
    private String plateNumber;
    private String brand;
    private int manufactureYear;

    public Vehicle() {
    }

    public Vehicle(int id, int ownerId, String plateNumber, String brand, int manufactureYear) {
        this.id = id;
        this.ownerId = ownerId;
        this.plateNumber = plateNumber;
        this.brand = brand;
        this.manufactureYear = manufactureYear;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(int ownerId) {
        this.ownerId = ownerId;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getManufactureYear() {
        return manufactureYear;
    }

    public void setManufactureYear(int manufactureYear) {
        this.manufactureYear = manufactureYear;
    }

    public String getEscapedBrand() {
        return escape(brand);
    }

    public String getEscapedPlate() {
        return escape(plateNumber);
    }

    private static String escape(String value) {
        return value == null ? "" : value.replaceAll("<", "&lt;").replaceAll(">", "&gt;");
    }
}
