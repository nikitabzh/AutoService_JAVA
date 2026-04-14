package com.autoservice.servlet;

import com.autoservice.dao.ServiceDao;
import com.autoservice.model.Service;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name = "ServiceListServlet", urlPatterns = "/services")
public class ServiceListServlet extends HttpServlet {
    private final ServiceDao serviceDao = new ServiceDao();
    private final int pageSize = 15;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String q = req.getParameter("q");
        String status = req.getParameter("status"); // Получаем фильтр

        int page = 1;
        try {
            if (req.getParameter("page") != null) {
                page = Math.max(1, Integer.parseInt(req.getParameter("page")));
            }

            int total = serviceDao.countServices(q, status);
            int pages = (int) Math.ceil((double) total / pageSize);
            if (page > pages && pages > 0) page = pages;

            List<Service> services = serviceDao.findServices(q, status, page, pageSize);

            req.setAttribute("services", services);
            req.setAttribute("query", q);
            req.setAttribute("status", status); // Прокидываем обратно в JSP
            req.setAttribute("page", page);
            req.setAttribute("pages", pages);

            req.getRequestDispatcher("/WEB-INF/views/services.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}