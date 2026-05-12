package com.autoservice.service;

import com.autoservice.dao.StatsDao;

import java.sql.SQLException;

public class StatsService {
    private final StatsDao statsDao = new StatsDao();

    public int getTotalOwners() throws SQLException {
        return statsDao.totalOwners();
    }

    public int getTotalVehicles() throws SQLException {
        return statsDao.totalVehicles();
    }

    public int getTotalServices() throws SQLException {
        return statsDao.totalServices();
    }

    public String getMostPopularBrand() throws SQLException {
        return statsDao.mostPopularBrand();
    }
}