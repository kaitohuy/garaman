package com.garaman.servlet;

import com.garaman.dao.AppointmentDAO;
import com.garaman.dao.ServiceAssignmentDAO;
import com.garaman.dao.SparePartUsageDAO;
import com.garaman.dao.TechnicianDAO;
import com.garaman.database.DatabaseConnection;
import com.garaman.model.ServiceAssignment;
import com.garaman.model.SparePartUsage;
import com.garaman.model.Technician;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;
import java.util.List;

@WebServlet(name = "ServiceAssignmentServlet", urlPatterns = { "/service-assignment" })
public class ServiceAssignmentServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		HttpSession sess = req.getSession(false);
		String role = (sess != null) ? (String) sess.getAttribute("role") : null;
		if (role == null || !"STAFF".equalsIgnoreCase(role)) {
			resp.sendRedirect("login.jsp");
			return;
		}

		String idStr = req.getParameter("appointmentId");
		if (idStr == null) {
			resp.sendRedirect("reception");
			return;
		}

		int appointmentId = Integer.parseInt(idStr);

	    try (Connection conn = DatabaseConnection.getConnection()) {
	        // NEW: lấy code
	        AppointmentDAO apDAO = new AppointmentDAO(conn);
	        String appointmentCode = apDAO.getCodeById(appointmentId);

	        ServiceAssignmentDAO saDAO = new ServiceAssignmentDAO(conn);
	        SparePartUsageDAO spDAO   = new SparePartUsageDAO(conn);
	        TechnicianDAO techDao     = new TechnicianDAO(conn);

	        List<ServiceAssignment> services = saDAO.findByAppointmentId(appointmentId);
	        List<SparePartUsage>    parts    = spDAO.findByAppointmentId(appointmentId);
	        List<Technician>        technicians = techDao.getTechniciansByAppointment(appointmentId);

	        float totalServicePrice = 0f;
	        for (ServiceAssignment sa : services) if (sa.getServicePrice()!=null) totalServicePrice += sa.getServicePrice();

	        float totalSparePrice = 0f;
	        for (SparePartUsage u : parts) if (u.getTotalPrice()!=null) totalSparePrice += u.getTotalPrice();

	        req.setAttribute("appointmentId", appointmentId);
	        req.setAttribute("appointmentCode", appointmentCode); 
	        req.setAttribute("services", services);
	        req.setAttribute("parts", parts);
	        req.setAttribute("totalServicePrice", totalServicePrice);
	        req.setAttribute("totalSparePrice", totalSparePrice);
	        req.setAttribute("grandTotal", totalServicePrice + totalSparePrice);
	        req.setAttribute("technicians", technicians);

	        req.getRequestDispatcher("/viewServiceAndSparePart.jsp").forward(req, resp);
	    } catch (Exception e) {
	        throw new ServletException(e);
	    }
	  }
}
