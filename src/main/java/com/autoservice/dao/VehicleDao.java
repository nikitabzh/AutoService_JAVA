package com.autoservice.dao;

import com.autoservice.model.Vehicle;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehicleDao {
    public List<Vehicle> findVehicles(String query, int page, int pageSize) throws SQLException {
        int offset = (page - 1) * pageSize;
        String sql = "SELECT id, owner_id, plate_number, brand, manufacture_year FROM vehicles WHERE " +
                "(lower(plate_number) LIKE ? OR lower(brand) LIKE ?) ORDER BY id LIMIT ? OFFSET ?";

        try (Connection c = DbUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            String term = query == null ? "%" : "%" + query.toLowerCase().replaceAll("%", "\\%").replaceAll("_", "\\_") + "%";
            p.setString(1, term);
            p.setString(2, term);
            p.setInt(3, pageSize);
            p.setInt(4, offset);
            ResultSet rs = p.executeQuery();
            List<Vehicle> result = new ArrayList<>();
            while (rs.next()) {//берем данные из строки результата и передаем их в конструктор класса
                result.add(new Vehicle(rs.getInt("id"), rs.getInt("owner_id"), rs.getString("plate_number"), rs.getString("brand"), rs.getInt("manufacture_year")));
            }
            return result;
        }
    }

    public int countVehicles(String query) throws SQLException {
        String sql = "SELECT count(*) FROM vehicles WHERE (lower(plate_number) LIKE ? OR lower(brand) LIKE ?)";
        try (Connection c = DbUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            String term = query == null ? "%" : "%" + query.toLowerCase().replaceAll("%", "\\%").replaceAll("_", "\\_") + "%";
            p.setString(1, term);
            p.setString(2, term);
            ResultSet rs = p.executeQuery();
            rs.next();
            return rs.getInt(1);
        }
    }

    public Vehicle findById(int id) throws SQLException {
        String sql = "SELECT id, owner_id, plate_number, brand, manufacture_year FROM vehicles WHERE id = ?";
        try (Connection c = DbUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, id);
            ResultSet rs = p.executeQuery();
            if (rs.next()) {
                return new Vehicle(rs.getInt("id"), rs.getInt("owner_id"), rs.getString("plate_number"), rs.getString("brand"), rs.getInt("manufacture_year"));
            }
            return null;
        }
    }

    public void save(Vehicle vehicle) throws SQLException {
        if (vehicle.getId() > 0) {
            String sql = "UPDATE vehicles SET owner_id = ?, plate_number = ?, brand = ?, manufacture_year = ? WHERE id = ?";
            try (Connection c = DbUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
                p.setInt(1, vehicle.getOwnerId());
                p.setString(2, vehicle.getPlateNumber());
                p.setString(3, vehicle.getBrand());
                p.setInt(4, vehicle.getManufactureYear());
                p.setInt(5, vehicle.getId());
                p.executeUpdate();
            }
        } else {
            String sql = "INSERT INTO vehicles (owner_id, plate_number, brand, manufacture_year) VALUES (?, ?, ?, ?)";
            try (Connection c = DbUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                p.setInt(1, vehicle.getOwnerId());
                p.setString(2, vehicle.getPlateNumber());
                p.setString(3, vehicle.getBrand());
                p.setInt(4, vehicle.getManufactureYear());
                p.executeUpdate();
                ResultSet generated = p.getGeneratedKeys();
                if (generated.next()) {
                    vehicle.setId(generated.getInt(1));
                }
            }
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM vehicles WHERE id = ?";
        try (Connection c = DbUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, id);
            p.executeUpdate();
        }
    }
}
