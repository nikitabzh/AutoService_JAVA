package com.autoservice.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StatsDao {
    public int totalOwners() throws SQLException {
        return singleValue("SELECT count(*) FROM owners");
    }

    public int totalVehicles() throws SQLException {
        return singleValue("SELECT count(*) FROM vehicles");
    }

    public int totalServices() throws SQLException {
        return singleValue("SELECT count(*) FROM services");
    }

    public String mostPopularBrand() throws SQLException {
        String sql = "SELECT brand FROM vehicles GROUP BY brand ORDER BY count(*) DESC LIMIT 1";
        try (Connection c = DbUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql); ResultSet rs = p.executeQuery()) {
            if (rs.next()) {
                return rs.getString(1);
            }
            return "-";
        }
    }

    private int singleValue(String sql) throws SQLException {
        try (Connection c = DbUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql); ResultSet rs = p.executeQuery()) {
            rs.next();// сразу переход к строке
            return rs.getInt(1);
        }
    }
}
