package com.autoservice.service;

import com.autoservice.dao.ServiceDao;
import com.autoservice.model.Service;

import java.sql.SQLException;
import java.util.List;

public class RepairService {
    private final ServiceDao serviceDao = new ServiceDao();

    public List<Service> getRepairJournal(String query, String status, int page, int pageSize) throws SQLException {
        return serviceDao.findServices(query, status, page, pageSize);
    }

    public int getPagesCount(String query, String status, int pageSize) throws SQLException {
        int total = serviceDao.countServices(query, status);
        return (int) Math.ceil((double) total / pageSize);
    }

    public Service getRepairById(int id) throws SQLException {
        return serviceDao.findById(id);
    }

    public void saveRepair(Service s) throws SQLException {
        serviceDao.save(s);
    }

    public void deleteRepair(int id) throws SQLException {
        serviceDao.delete(id);
    }
}