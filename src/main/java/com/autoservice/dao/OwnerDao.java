package com.autoservice.dao;

import com.autoservice.model.Owner;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OwnerDao {
    
    
    
    public List<Owner> findOwners(String query, int page, int pageSize) throws SQLException {
        
        
        int offset = (page - 1) * pageSize;
        String sql = "SELECT id, last_name, first_name, middle_name, phone FROM owners WHERE " +
                "(lower(last_name) LIKE ? OR lower(first_name) LIKE ? OR lower(middle_name) LIKE ? OR phone LIKE ?) " +
                "ORDER BY id LIMIT ? OFFSET ?";

        try (Connection c = DbUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            String term = query == null ? "%" : "%" + query.toLowerCase().replaceAll("%", "\\%").replaceAll("_", "\\_") + "%";
            p.setString(1, term);
            p.setString(2, term);
            p.setString(3, term);
            p.setString(4, term);
            p.setInt(5, pageSize);
            p.setInt(6, offset);
            ResultSet rs = p.executeQuery();
            List<Owner> result = new ArrayList<>();
            while (rs.next()) {
                result.add(new Owner(rs.getInt("id"), rs.getString("last_name"), rs.getString("first_name"), rs.getString("middle_name"), rs.getString("phone")));
            }
            return result;
        }
    }

    public int countOwners(String query) throws SQLException {
        String sql = "SELECT count(*) FROM owners WHERE (lower(last_name) LIKE ? OR lower(first_name) LIKE ? OR lower(middle_name) LIKE ? OR phone LIKE ?)";
        try (Connection c = DbUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            String term = query == null ? "%" : "%" + query.toLowerCase().replaceAll("%", "\\%").replaceAll("_", "\\_") + "%";
            p.setString(1, term);
            p.setString(2, term);
            p.setString(3, term);
            p.setString(4, term);
            ResultSet rs = p.executeQuery();
            rs.next();
            return rs.getInt(1);
        }
    }

    public Owner findById(int id) throws SQLException {
        String sql = "SELECT id, last_name, first_name, middle_name, phone FROM owners WHERE id = ?";
        try (Connection c = DbUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, id);
            ResultSet rs = p.executeQuery();
            if (rs.next()) {
                return new Owner(rs.getInt("id"), rs.getString("last_name"), rs.getString("first_name"), rs.getString("middle_name"), rs.getString("phone"));
            }
            return null;
        }
    }

    public void save(Owner owner) throws SQLException {
        if (owner.getId() > 0) { // ID уже есть
            String sql = "UPDATE owners SET last_name = ?, first_name = ?, middle_name = ?, phone = ? WHERE id = ?";
            try (Connection c = DbUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
                p.setString(1, owner.getLastName());
                p.setString(2, owner.getFirstName());
                p.setString(3, owner.getMiddleName());
                p.setString(4, owner.getPhone());
                p.setInt(5, owner.getId());
                p.executeUpdate();
            }
        } else {
            String sql = "INSERT INTO owners (last_name, first_name, middle_name, phone) VALUES (?, ?, ?, ?)";
            try (Connection c = DbUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                p.setString(1, owner.getLastName());
                p.setString(2, owner.getFirstName());
                p.setString(3, owner.getMiddleName());
                p.setString(4, owner.getPhone());
                p.executeUpdate();
                ResultSet generated = p.getGeneratedKeys();
                if (generated.next()) {
                    owner.setId(generated.getInt(1)); //получ. актуальный ID
                }
            }
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM owners WHERE id = ?";
        try (Connection c = DbUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, id);
            p.executeUpdate();
        }
    }
}
