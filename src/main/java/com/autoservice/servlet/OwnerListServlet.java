package com.autoservice.servlet;

import com.autoservice.dao.OwnerDao;
import com.autoservice.model.Owner;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name = "OwnerListServlet", urlPatterns = "/owners")
public class OwnerListServlet extends HttpServlet {
    private final OwnerDao ownerDao = new OwnerDao();
    private final int pageSize = 20;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String q = req.getParameter("q");
        int page = 1;
        try {
            if (req.getParameter("page") != null) {
                page = Math.max(1, Integer.parseInt(req.getParameter("page")));
            }
            int total = ownerDao.countOwners(q);
            int pages = (int) Math.ceil((double) total / pageSize);
            if (page > pages && pages > 0) page = pages;
            List<Owner> owners = ownerDao.findOwners(q, page, pageSize);
            req.setAttribute("owners", owners);
            req.setAttribute("query", q);
            req.setAttribute("page", page);
            req.setAttribute("pages", pages);
            req.getRequestDispatcher("/WEB-INF/views/owners.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
