package com.autoservice.servlet;

import com.autoservice.dao.StatsDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet(name = "StatsServlet", urlPatterns = "/stats")
public class StatsServlet extends HttpServlet {
    private final StatsDao statsDao = new StatsDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            req.setAttribute("totalOwners", statsDao.totalOwners());
            req.setAttribute("totalVehicles", statsDao.totalVehicles());
            req.setAttribute("totalServices", statsDao.totalServices());
            req.setAttribute("popularBrand", statsDao.mostPopularBrand());
            req.getRequestDispatcher("/WEB-INF/views/stats.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
