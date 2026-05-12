package com.autoservice.service;

import com.autoservice.dao.EmployeeDao;
import com.autoservice.model.Employee;

import java.sql.SQLException;
import java.util.List;

public class EmployeeService {
    private final EmployeeDao employeeDao = new EmployeeDao();

    public List<Employee> getAllEmployees() throws SQLException {
        return employeeDao.findAll();
    }
}