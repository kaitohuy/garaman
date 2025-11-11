package com.garaman.servlet;

import com.garaman.dao.ServiceDAO;
import com.garaman.database.DatabaseConnection;
import com.garaman.model.Service;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name="ServiceServlet", urlPatterns={"/add-service"})
public class ServiceServlet extends HttpServlet {

    // Hiển thị form chọn service
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession sess = req.getSession(false);
        String role = (sess != null) ? (String) sess.getAttribute("role") : null;
        if (role == null || !"STAFF".equalsIgnoreCase(role)) {
            resp.sendRedirect("login.jsp");
            return;
        }

        String appointmentIdStr = req.getParameter("appointmentId");
        if (appointmentIdStr == null) {
            resp.sendRedirect("reception");
            return;
        }
        int appointmentId = Integer.parseInt(appointmentIdStr);

        String keyword = req.getParameter("q"); // ô search
        try (Connection conn = DatabaseConnection.getConnection()) {
            ServiceDAO serviceDAO = new ServiceDAO(conn);

            List<Service> services;
            if (keyword != null && !keyword.trim().isEmpty()) {
                services = serviceDAO.searchByServiceName(keyword.trim());
            } else {
                services = serviceDAO.getAllService();
            }

            req.setAttribute("appointmentId", appointmentId);
            req.setAttribute("keyword", keyword);
            req.setAttribute("services", services);

            req.getRequestDispatcher("/ViewAddService.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    // Submit các service đã tick
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession sess = req.getSession(false);
        String role = (sess != null) ? (String) sess.getAttribute("role") : null;
        if (role == null || !"STAFF".equalsIgnoreCase(role)) {
            resp.sendRedirect("login.jsp");
            return;
        }

        // Lấy appointmentId
        String appointmentIdStr = req.getParameter("appointmentId");
        if (appointmentIdStr == null) {
            resp.sendRedirect("reception");
            return;
        }
        int appointmentId = Integer.parseInt(appointmentIdStr);

        // Lấy tất cả checkbox đã chọn
        // name="serviceId" multiple => request.getParameterValues
        String[] selectedIds = req.getParameterValues("serviceId");

        if (selectedIds != null && selectedIds.length > 0) {
            try (Connection conn = DatabaseConnection.getConnection()) {
                conn.setAutoCommit(false); // nhóm insert

                ServiceDAO serviceDAO = new ServiceDAO(conn);

                for (String sidStr : selectedIds) {
                    int serviceId = Integer.parseInt(sidStr);
                    serviceDAO.addServiceAssignment(appointmentId, serviceId);
                }

                conn.commit();
            } catch (SQLException e) {
                throw new ServletException(e);
            }
        }

        // xong -> quay lại màn ServiceAndSparePart của appointment đó
        resp.sendRedirect("service-assignment?appointmentId=" + appointmentId);
    }
}
