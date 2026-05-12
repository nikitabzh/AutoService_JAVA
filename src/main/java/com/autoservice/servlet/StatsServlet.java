package com.autoservice.servlet;

import com.autoservice.service.StatsService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet(name = "StatsServlet", urlPatterns = "/stats")
public class StatsServlet extends HttpServlet {
    private final StatsService statsService = new StatsService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            req.setAttribute("totalOwners", statsService.getTotalOwners());
            req.setAttribute("totalVehicles", statsService.getTotalVehicles());
            req.setAttribute("totalServices", statsService.getTotalServices());
            req.setAttribute("popularBrand", statsService.getMostPopularBrand());
            req.getRequestDispatcher("/WEB-INF/views/stats.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}