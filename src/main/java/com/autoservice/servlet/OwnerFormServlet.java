package com.autoservice.servlet;

import com.autoservice.service.OwnerService;
import com.autoservice.model.Owner;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet(name = "OwnerFormServlet", urlPatterns = "/owner/*")
public class OwnerFormServlet extends HttpServlet {
    private final OwnerService ownerService = new OwnerService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idStr = req.getPathInfo();
        if (idStr != null && idStr.startsWith("/")) idStr = idStr.substring(1);
        try {
            if (idStr != null && !idStr.isEmpty()) {
                Owner owner = ownerService.getOwnerById(Integer.parseInt(idStr));
                if (owner != null) req.setAttribute("owner", owner);
            }
            req.getRequestDispatcher("/WEB-INF/views/owner-form.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("delete".equals(action)) {
            try {
                ownerService.deleteOwner(Integer.parseInt(req.getParameter("id")));
            } catch (SQLException e) {
                throw new ServletException(e);
            }
            resp.sendRedirect(req.getContextPath() + "/owners");
            return;
        }

        Owner owner = new Owner();
        String id = req.getParameter("id");
        if (id != null && !id.isBlank()) owner.setId(Integer.parseInt(id));
        owner.setLastName(req.getParameter("lastName"));
        owner.setFirstName(req.getParameter("firstName"));
        owner.setMiddleName(req.getParameter("middleName"));
        owner.setPhone(req.getParameter("phone"));

        try {
            ownerService.saveOwner(owner);
            resp.sendRedirect(req.getContextPath() + "/owners");
        } catch (SQLException e) {
            if ("23505".equals(e.getSQLState())) {
                req.setAttribute("errorMessage", "Ошибка: Владелец с телефоном " + owner.getPhone() + " уже существует!");
                req.setAttribute("owner", owner);
                req.getRequestDispatcher("/WEB-INF/views/owner-form.jsp").forward(req, resp);
            } else {
                throw new ServletException(e);
            }
        }
    }
}