package com.autoservice.dao;

import com.autoservice.model.Service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServiceDao {
    public List<Service> findServices(String query, String status, int page, int pageSize) throws SQLException {
        int offset = (page - 1) * pageSize;

        StringBuilder sql = new StringBuilder(
                "SELECT s.*, v.plate_number, e.last_name || ' ' || e.first_name AS emp_name, " +
                        "(SELECT string_agg(p.part_name || ' (' || p.part_number || ')', ', ') FROM parts p WHERE p.service_id = s.id) as parts_list " +
                        "FROM services s JOIN vehicles v ON s.vehicle_id = v.id LEFT JOIN employees e ON s.employee_id = e.id " +
                        "WHERE (lower(v.plate_number) LIKE ? OR lower(s.issue_description) LIKE ?) "
        );

        if ("completed".equals(status)) {   //фильтрация по статусу
            sql.append(" AND s.completed_date IS NOT NULL ");
        } else if ("processing".equals(status)) {
            sql.append(" AND s.completed_date IS NULL ");
        }

        sql.append(" ORDER BY s.service_date DESC LIMIT ? OFFSET ?");

        try (Connection c = DbUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql.toString())) {
            String term = query == null ? "%" : "%" + query.toLowerCase() + "%";
            p.setString(1, term);
            p.setString(2, term);
            p.setInt(3, pageSize);
            p.setInt(4, offset);

            ResultSet rs = p.executeQuery();
            List<Service> result = new ArrayList<>();
            while (rs.next()) {
                Service s = new Service();
                s.setId(rs.getInt("id"));
                s.setServiceDate(rs.getDate("service_date"));
                s.setIssueDescription(rs.getString("issue_description"));
                s.setRepairDescription(rs.getString("repair_description"));
                s.setCompletedDate(rs.getDate("completed_date"));
                s.setVehiclePlate(rs.getString("plate_number"));
                s.setEmployeeName(rs.getString("emp_name"));
                s.setPartsUsed(rs.getString("parts_list"));
                result.add(s);
            }
            return result;
        }
    }

    public int countServices(String query, String status) throws SQLException { //пагинация
        StringBuilder sql = new StringBuilder(
                "SELECT count(*) FROM services s JOIN vehicles v ON s.vehicle_id = v.id " +
                        "WHERE (lower(v.plate_number) LIKE ? OR lower(s.issue_description) LIKE ?) "
        );

        if ("completed".equals(status)) {
            sql.append(" AND s.completed_date IS NOT NULL ");
        } else if ("processing".equals(status)) {
            sql.append(" AND s.completed_date IS NULL ");
        }

        try (Connection c = DbUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql.toString())) {
            String term = query == null ? "%" : "%" + query.toLowerCase() + "%";
            p.setString(1, term);
            p.setString(2, term);
            ResultSet rs = p.executeQuery();
            rs.next();
            return rs.getInt(1);
        }
    }

    public Service findById(int id) throws SQLException {
        String sql = "SELECT * FROM services WHERE id = ?";
        try (Connection c = DbUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, id);
            ResultSet rs = p.executeQuery();
            if (rs.next()) {
                Service s = new Service();
                s.setId(rs.getInt("id"));
                s.setVehicleId(rs.getInt("vehicle_id"));
                s.setEmployeeId(rs.getObject("employee_id") != null ? rs.getInt("employee_id") : null);
                s.setServiceDate(rs.getDate("service_date"));
                s.setIssueDescription(rs.getString("issue_description"));
                s.setRepairDescription(rs.getString("repair_description"));
                s.setCompletedDate(rs.getDate("completed_date"));
                return s;
            }
            return null;
        }
    }

    public void save(Service s) throws SQLException {
        if (s.getId() > 0) {
            String sql = "UPDATE services SET vehicle_id=?, employee_id=?, service_date=?, issue_description=?, repair_description=?, completed_date=? WHERE id=?";
            try (Connection c = DbUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
                p.setInt(1, s.getVehicleId());
                if (s.getEmployeeId() != null) p.setInt(2, s.getEmployeeId());
                else p.setNull(2, Types.INTEGER);
                p.setDate(3, s.getServiceDate());
                p.setString(4, s.getIssueDescription());
                p.setString(5, s.getRepairDescription());
                if (s.getCompletedDate() != null) p.setDate(6, s.getCompletedDate());
                else p.setNull(6, Types.DATE);
                p.setInt(7, s.getId());
                p.executeUpdate();
            }
        } else {
            String sql = "INSERT INTO services (vehicle_id, employee_id, service_date, issue_description, repair_description, completed_date) VALUES (?, ?, ?, ?, ?, ?)";
            try (Connection c = DbUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
                p.setInt(1, s.getVehicleId());
                if (s.getEmployeeId() != null) p.setInt(2, s.getEmployeeId());
                else p.setNull(2, Types.INTEGER);
                p.setDate(3, s.getServiceDate());
                p.setString(4, s.getIssueDescription());
                p.setString(5, s.getRepairDescription());
                if (s.getCompletedDate() != null) p.setDate(6, s.getCompletedDate());
                else p.setNull(6, Types.DATE);
                p.executeUpdate();
            }
        }
    }

    public void delete(int id) throws SQLException {
        try (Connection c = DbUtil.getConnection(); PreparedStatement p = c.prepareStatement("DELETE FROM services WHERE id = ?")) {
            p.setInt(1, id);
            p.executeUpdate();
        }
    }
}