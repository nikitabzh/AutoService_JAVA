package com.autoservice.servlet;

import com.autoservice.service.VehicleService;
import com.autoservice.model.Vehicle;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet(name = "VehicleFormServlet", urlPatterns = "/vehicle/*")
public class VehicleFormServlet extends HttpServlet {
    private final VehicleService vehicleService = new VehicleService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idStr = req.getPathInfo();
        if (idStr != null && idStr.startsWith("/")) idStr = idStr.substring(1);
        try {
            if (idStr != null && !idStr.isEmpty()) {
                Vehicle vehicle = vehicleService.getVehicleById(Integer.parseInt(idStr));
                if (vehicle != null) req.setAttribute("vehicle", vehicle);
            }
            req.getRequestDispatcher("/WEB-INF/views/vehicle-form.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("delete".equals(action)) {
            try {
                vehicleService.deleteVehicle(Integer.parseInt(req.getParameter("id")));
            } catch (SQLException e) {
                throw new ServletException(e);
            }
            resp.sendRedirect(req.getContextPath() + "/vehicles");
            return;
        }

        Vehicle vehicle = new Vehicle();
        String id = req.getParameter("id");
        if (id != null && !id.isBlank()) vehicle.setId(Integer.parseInt(id));
        vehicle.setOwnerId(Integer.parseInt(req.getParameter("ownerId")));
        vehicle.setPlateNumber(req.getParameter("plateNumber"));
        vehicle.setBrand(req.getParameter("brand"));
        vehicle.setManufactureYear(Integer.parseInt(req.getParameter("manufactureYear")));

        try {
            vehicleService.saveVehicle(vehicle);
            resp.sendRedirect(req.getContextPath() + "/vehicles");
        } catch (SQLException e) {
            if ("23505".equals(e.getSQLState())) {
                req.setAttribute("errorMessage", "Ошибка: ТС с номером " + vehicle.getPlateNumber() + " уже существует!");
                req.setAttribute("vehicle", vehicle);
                req.getRequestDispatcher("/WEB-INF/views/vehicle-form.jsp").forward(req, resp);
            } else {
                throw new ServletException(e);
            }
        }
    }
}