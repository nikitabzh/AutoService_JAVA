package com.autoservice.servlet;

import com.autoservice.dao.EmployeeDao;
import com.autoservice.dao.ServiceDao;
import com.autoservice.model.Service;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;

@WebServlet(name = "ServiceFormServlet", urlPatterns = "/service/*")
public class ServiceFormServlet extends HttpServlet {
    private final ServiceDao serviceDao = new ServiceDao();
    private final EmployeeDao employeeDao = new EmployeeDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idStr = req.getPathInfo();
        if (idStr != null && idStr.startsWith("/")) idStr = idStr.substring(1);
        try {
            if (idStr != null && !idStr.isEmpty()) {
                Service service = serviceDao.findById(Integer.parseInt(idStr));
                req.setAttribute("service", service);
            }
            req.setAttribute("employees", employeeDao.findAll());
            req.getRequestDispatcher("/WEB-INF/views/service-form.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("delete".equals(action)) {
                serviceDao.delete(Integer.parseInt(req.getParameter("id")));
            } else {
                Service s = new Service();
                String id = req.getParameter("id");
                if (id != null && !id.isBlank()) s.setId(Integer.parseInt(id));
                s.setVehicleId(Integer.parseInt(req.getParameter("vehicleId")));

                String empId = req.getParameter("employeeId");
                s.setEmployeeId((empId != null && !empId.isBlank()) ? Integer.parseInt(empId) : null);

                s.setServiceDate(Date.valueOf(req.getParameter("serviceDate")));
                s.setIssueDescription(req.getParameter("issueDescription"));
                s.setRepairDescription(req.getParameter("repairDescription"));

                String compDate = req.getParameter("completedDate");
                s.setCompletedDate((compDate != null && !compDate.isBlank()) ? Date.valueOf(compDate) : null);

                serviceDao.save(s);
            }
            resp.sendRedirect(req.getContextPath() + "/services");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}