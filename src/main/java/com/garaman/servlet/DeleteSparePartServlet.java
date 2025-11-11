package com.garaman.servlet;

import com.garaman.dao.SparePartUsageDAO;
import com.garaman.database.DatabaseConnection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

@WebServlet("/delete-sparepart")
public class DeleteSparePartServlet extends HttpServlet {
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

        String apptStr      = req.getParameter("appointmentId");
        String sparePartStr = req.getParameter("sparePartId");

        if (apptStr == null || sparePartStr == null) {
            resp.sendRedirect("reception");
            return;
        }

        int appointmentId;
        int sparePartId;
        try {
            appointmentId = Integer.parseInt(apptStr);
            sparePartId   = Integer.parseInt(sparePartStr);
        } catch (NumberFormatException e) {
            resp.sendRedirect("reception");
            return;
        }

        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);

            SparePartUsageDAO dao = new SparePartUsageDAO(conn);
            dao.deleteSparePartFromAppointment(appointmentId, sparePartId);

            conn.commit();
        } catch (SQLException e) {
            throw new ServletException(e);
        }

        resp.sendRedirect("service-assignment?appointmentId=" + appointmentId);
    }
}
