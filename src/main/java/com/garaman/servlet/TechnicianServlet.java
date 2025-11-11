package com.garaman.servlet;

import com.garaman.dao.TechnicianAssignmentDAO;
import com.garaman.dao.TechnicianDAO;
import com.garaman.database.DatabaseConnection;
import com.garaman.model.Technician;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name = "TechnicianServlet", urlPatterns = {"/add-technician"})
public class TechnicianServlet extends HttpServlet {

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
        String keyword = req.getParameter("q");

        try (Connection conn = DatabaseConnection.getConnection()) {
            TechnicianDAO dao = new TechnicianDAO(conn);
            List<Technician> technicians;

            if (keyword != null && !keyword.trim().isEmpty()) {
                technicians = dao.searchTechnicians(keyword.trim());
            } else {
                technicians = dao.getAllTechnicians();
            }

            req.setAttribute("appointmentId", appointmentId);
            req.setAttribute("keyword", keyword);
            req.setAttribute("technicians", technicians);
            req.getRequestDispatcher("/ViewAddTechnician.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession sess = req.getSession(false);
        String role = (sess != null) ? (String) sess.getAttribute("role") : null;
        if (role == null || !"STAFF".equalsIgnoreCase(role)) {
            resp.sendRedirect("login.jsp");
            return;
        }

        String appointmentIdStr = req.getParameter("appointmentId");
        String[] techIds = req.getParameterValues("technicianId");

        if (appointmentIdStr == null || techIds == null || techIds.length == 0) {
            resp.sendRedirect("service-assignment?appointmentId=" + (appointmentIdStr != null ? appointmentIdStr : ""));
            return;
        }

        int appointmentId = Integer.parseInt(appointmentIdStr);

        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);

            TechnicianAssignmentDAO taDAO = new TechnicianAssignmentDAO(conn);
            for (String s : techIds) {
                int technicianId = Integer.parseInt(s);
                taDAO.assignTechnicianToAppointment(appointmentId, technicianId);
            }

            conn.commit();
        } catch (SQLException e) {
            throw new ServletException(e);
        }

        resp.sendRedirect("service-assignment?appointmentId=" + appointmentId);
    }
}
