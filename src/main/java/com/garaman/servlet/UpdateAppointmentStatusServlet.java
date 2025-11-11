package com.garaman.servlet;

import com.garaman.dao.AppointmentDAO;
import com.garaman.database.DatabaseConnection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

@WebServlet("/update-appointment-status")
public class UpdateAppointmentStatusServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession sess = req.getSession(false);
        String role = (sess != null) ? (String) sess.getAttribute("role") : null;

        // Chỉ STAFF mới có quyền hoàn tất cuộc hẹn
        if (role == null || !"STAFF".equalsIgnoreCase(role)) {
            resp.sendRedirect("login.jsp");
            return;
        }

        String apptStr = req.getParameter("appointmentId");
        String newStatus = req.getParameter("status");

        if (apptStr == null || newStatus == null) {
            resp.sendRedirect("reception");
            return;
        }

        int appointmentId;
        try {
            appointmentId = Integer.parseInt(apptStr);
        } catch (NumberFormatException e) {
            resp.sendRedirect("reception");
            return;
        }

        try (Connection conn = DatabaseConnection.getConnection()) {
            AppointmentDAO dao = new AppointmentDAO(conn);
            boolean success = dao.updateStatus(appointmentId, newStatus);

            if (success) {
                sess.setAttribute("flash_success", "Appointment #" + appointmentId + " marked as " + newStatus + ".");
            } else {
                sess.setAttribute("flash_error", "Failed to update appointment status.");
            }

        } catch (SQLException e) {
            throw new ServletException(e);
        }

        // Quay lại màn hình Reception
        resp.sendRedirect("reception");
    }
}
