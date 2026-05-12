package com.autoservice.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbUtil {
    private static final String JDBC_URL = "jdbc:postgresql://localhost:5432/autoservice";
    private static final String JDBC_USER = "autoservice_user";
    private static final String JDBC_PASSWORD = "autoservice_pass";

    static {
        try {
            Class.forName("org.postgresql.Driver"); //загрузка драйвера
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("PostgreSQL JDBC Driver not found", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
    }
}
