package com.autoservice.dao;

import com.autoservice.model.Employee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDao {
    public List<Employee> findAll() throws SQLException {
        String sql = "SELECT * FROM employees ORDER BY id";
        try (Connection c = DbUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql); ResultSet rs = p.executeQuery()) {
            List<Employee> result = new ArrayList<>();
            while (rs.next()) {
                Employee e = new Employee();
                e.setId(rs.getInt("id"));
                e.setLastName(rs.getString("last_name"));
                e.setFirstName(rs.getString("first_name"));
                e.setMiddleName(rs.getString("middle_name"));
                e.setPosition(rs.getString("position"));
                e.setPhone(rs.getString("phone"));
                e.setWorkExperienceYears(rs.getInt("work_experience_years"));
                e.setSalary(rs.getDouble("salary"));
                result.add(e);
            }
            return result;
        }
    }
}