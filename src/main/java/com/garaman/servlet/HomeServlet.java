package com.garaman.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

// Thêm các import cần thiết
import com.garaman.dao.AppointmentDAO;
import com.garaman.dao.SparePartDAO;
import com.garaman.database.DatabaseConnection;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        String role = (session != null) ? (String) session.getAttribute("role") : null;
        String viewParam = request.getParameter("view");
        
        // Xác định viewMode
        String viewMode;
        if (viewParam != null) {
            viewMode = viewParam.toLowerCase();
        } else if (role != null) {
            viewMode = "CUSTOMER".equalsIgnoreCase(role) ? "customer" : "staff";
        } else {
            viewMode = "public";
        }
        
        boolean isCustomer = "customer".equals(viewMode);
        boolean isStaff = "staff".equals(viewMode);
        
        // ======================================================
        // BỔ SUNG LOGIC LẤY DỮ LIỆU THẬT
        // ======================================================
        if (isStaff) {
            try (Connection conn = DatabaseConnection.getConnection()) {
                AppointmentDAO appointmentDAO = new AppointmentDAO(conn);
                SparePartDAO sparePartDAO = new SparePartDAO(conn);

                // Gọi các hàm đếm
                int totalAppointments = appointmentDAO.countTotalAppointments();
                int pendingAppointments = appointmentDAO.countPendingAppointments();
                int totalSpareParts = sparePartDAO.countTotalPartTypes();
                
                // Gửi dữ liệu sang JSP
                request.setAttribute("totalAppointments", totalAppointments);
                request.setAttribute("pendingAppointments", pendingAppointments);
                request.setAttribute("totalSpareParts", totalSpareParts);

            } catch (SQLException e) {
                e.printStackTrace();
                // Có thể set giá trị mặc định nếu có lỗi
                request.setAttribute("totalAppointments", 0);
                request.setAttribute("pendingAppointments", 0);
                request.setAttribute("totalSpareParts", 0);
            }
        }
        
        // Phần code còn lại giữ nguyên
        String ctaHref = isCustomer ? "booking.jsp" : (isStaff ? "reception" : "login.jsp");
        String ctaText = isCustomer ? "Booking Appointment" : (isStaff ? "Reception Vehicle" : "Login");
        
        String h1 = isCustomer ? "Manage your Vehicle faster & smarter"
                     : isStaff ? "Manage reception & assignments faster"
                               : "Manage your garage faster & smarter";
        
        String p1 = isCustomer
            ? "Book appointments, receive vehicles, assign technicians, manage spare parts & invoices — all in one platform."
            : isStaff
            ? "Look up bookings, receive vehicles, assign technicians efficiently."
            : "Book appointments, receive vehicles, assign technicians, manage spare parts & invoices — all in one platform.";
        
        boolean loggedIn = (session != null && session.getAttribute("username") != null);
        
        // Set attributes để JSP sử dụng
        request.setAttribute("viewMode", viewMode);
        request.setAttribute("isCustomer", isCustomer);
        request.setAttribute("isStaff", isStaff);
        request.setAttribute("ctaHref", ctaHref);
        request.setAttribute("ctaText", ctaText);
        request.setAttribute("h1", h1);
        request.setAttribute("p1", p1);
        request.setAttribute("loggedIn", loggedIn);
        
        // Forward đến JSP
        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}