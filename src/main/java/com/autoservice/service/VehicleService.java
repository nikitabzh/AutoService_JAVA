package com.autoservice.service;

import com.autoservice.dao.VehicleDao;
import com.autoservice.model.Vehicle;

import java.sql.SQLException;
import java.util.List;

public class VehicleService {
    private final VehicleDao vehicleDao = new VehicleDao();

    public List<Vehicle> getVehicles(String query, int page, int pageSize) throws SQLException {
        return vehicleDao.findVehicles(query, page, pageSize);
    }

    public int getPagesCount(String query, int pageSize) throws SQLException {
        int total = vehicleDao.countVehicles(query);
        return (int) Math.ceil((double) total / pageSize);
    }

    public Vehicle getVehicleById(int id) throws SQLException {
        return vehicleDao.findById(id);
    }

    public void saveVehicle(Vehicle vehicle) throws SQLException {
        vehicleDao.save(vehicle);
    }

    public void deleteVehicle(int id) throws SQLException {
        vehicleDao.delete(id);
    }
}