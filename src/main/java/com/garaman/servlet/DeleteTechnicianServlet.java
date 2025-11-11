package com.garaman.servlet;

import com.garaman.dao.TechnicianAssignmentDAO;
import com.garaman.database.DatabaseConnection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

@WebServlet("/delete-technician")
public class DeleteTechnicianServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession sess = req.getSession(false);
        String role = (sess != null) ? (String) sess.getAttribute("role") : null;
        if (role == null || !"STAFF".equalsIgnoreCase(role)) {
            resp.sendRedirect("login.jsp");
            return;
        }

        String apptStr = req.getParameter("appointmentId");
        String techStr = req.getParameter("technicianId");

        if (apptStr == null || techStr == null) {
            resp.sendRedirect("reception");
            return;
        }

        int appointmentId;
        int technicianId;
        try {
            appointmentId = Integer.parseInt(apptStr);
            technicianId  = Integer.parseInt(techStr);
        } catch (NumberFormatException e) {
            resp.sendRedirect("reception");
            return;
        }

        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);

            TechnicianAssignmentDAO dao = new TechnicianAssignmentDAO(conn);
            dao.deleteTechnicianFromAppointment(appointmentId, technicianId);

            conn.commit();
        } catch (SQLException e) {
            throw new ServletException(e);
        }

        resp.sendRedirect("service-assignment?appointmentId=" + appointmentId);
    }
}
