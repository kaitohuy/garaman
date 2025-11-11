package com.garaman.servlet;

import com.garaman.dao.SparePartDAO;
import com.garaman.database.DatabaseConnection;
import com.garaman.model.SparePart;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name="SparePartServlet", urlPatterns={"/add-sparepart"})
public class SparePartServlet extends HttpServlet {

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
            SparePartDAO spDAO = new SparePartDAO(conn);

            List<SparePart> parts;
            if (keyword != null && !keyword.trim().isEmpty()) {
                parts = spDAO.searchByPartNameOrCode(keyword.trim());
            } else {
                parts = spDAO.getAllSparePart();
            }

            req.setAttribute("appointmentId", appointmentId);
            req.setAttribute("keyword", keyword);
            req.setAttribute("parts", parts);

            req.getRequestDispatcher("/ViewAddSparePart.jsp").forward(req, resp);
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
        if (appointmentIdStr == null) {
            resp.sendRedirect("reception");
            return;
        }
        int appointmentId = Integer.parseInt(appointmentIdStr);

        // Lấy tất cả sparePart đã chọn
        // name="partId" multiple
        String[] selectedIds = req.getParameterValues("partId");

        // Với mỗi partId được tick, cũng sẽ có 1 input hidden/number name="qty_[partId]"
        // nên ta sẽ đọc số lượng tương ứng
        if (selectedIds != null && selectedIds.length > 0) {
            try (Connection conn = DatabaseConnection.getConnection()) {
                conn.setAutoCommit(false);

                SparePartDAO spDAO = new SparePartDAO(conn);

                for (String pidStr : selectedIds) {
                    int sparePartId = Integer.parseInt(pidStr);

                    String qtyParam = req.getParameter("qty_" + pidStr);
                    int quantity = 1;
                    if (qtyParam != null && !qtyParam.isEmpty()) {
                        try {
                            quantity = Integer.parseInt(qtyParam);
                            if (quantity < 1) quantity = 1;
                        } catch (NumberFormatException ignore) {}
                    }

                    spDAO.addSparePartUsage(appointmentId, sparePartId, quantity);
                }

                conn.commit();
            } catch (SQLException e) {
                throw new ServletException(e);
            }
        }

        resp.sendRedirect("service-assignment?appointmentId=" + appointmentId);
    }
}
