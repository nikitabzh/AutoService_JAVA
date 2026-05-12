package com.autoservice.servlet;

import com.autoservice.service.EmployeeService;
import com.autoservice.service.RepairService;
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
    private final RepairService repairService = new RepairService();
    private final EmployeeService employeeService = new EmployeeService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idStr = req.getPathInfo();
        if (idStr != null && idStr.startsWith("/")) idStr = idStr.substring(1);
        try {
            if (idStr != null && !idStr.isEmpty()) {
                Service service = repairService.getRepairById(Integer.parseInt(idStr));
                req.setAttribute("service", service);
            }
            req.setAttribute("employees", employeeService.getAllEmployees());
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
                repairService.deleteRepair(Integer.parseInt(req.getParameter("id")));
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

                repairService.saveRepair(s);
            }
            resp.sendRedirect(req.getContextPath() + "/services");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}