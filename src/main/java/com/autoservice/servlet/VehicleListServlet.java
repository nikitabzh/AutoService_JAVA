package com.autoservice.servlet;

import com.autoservice.dao.VehicleDao;
import com.autoservice.model.Vehicle;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name = "VehicleListServlet", urlPatterns = "/vehicles")
public class VehicleListServlet extends HttpServlet {
    private final VehicleDao vehicleDao = new VehicleDao();
    private final int pageSize = 20;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String q = req.getParameter("q");
        int page = 1;
        try {
            if (req.getParameter("page") != null) {
                page = Math.max(1, Integer.parseInt(req.getParameter("page")));
            }
            int total = vehicleDao.countVehicles(q);
            int pages = (int) Math.ceil((double) total / pageSize);
            if (page > pages && pages > 0) page = pages;
            List<Vehicle> vehicles = vehicleDao.findVehicles(q, page, pageSize);
            req.setAttribute("vehicles", vehicles);
            req.setAttribute("query", q);
            req.setAttribute("page", page);
            req.setAttribute("pages", pages);
            req.getRequestDispatcher("/WEB-INF/views/vehicles.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
