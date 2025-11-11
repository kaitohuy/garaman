package com.garaman.servlet;

import com.garaman.dao.ServiceAssignmentDAO;
import com.garaman.database.DatabaseConnection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

@WebServlet("/delete-service")
public class DeleteServiceServlet extends HttpServlet {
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
        String svcStr  = req.getParameter("serviceId");

        if (apptStr == null || svcStr == null) {
            resp.sendRedirect("reception");
            return;
        }

        int appointmentId;
        int serviceId;
        try {
            appointmentId = Integer.parseInt(apptStr);
            serviceId     = Integer.parseInt(svcStr);
        } catch (NumberFormatException e) {
            resp.sendRedirect("reception");
            return;
        }

        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);

            ServiceAssignmentDAO dao = new ServiceAssignmentDAO(conn);
            dao.deleteServiceFromAppointment(appointmentId, serviceId);

            conn.commit();
        } catch (SQLException e) {
            throw new ServletException(e);
        }

        resp.sendRedirect("service-assignment?appointmentId=" + appointmentId);
    }
}
