package com.garaman.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.garaman.dao.AppointmentDAO;
import com.garaman.dao.CustomerDAO;
import com.garaman.dao.PersonNameDAO;
import com.garaman.database.DatabaseConnection;
import com.garaman.model.Appointment;
import com.garaman.model.Customer;
import com.garaman.model.PersonName;

@WebServlet(name = "AppointmentServlet", urlPatterns = { "/booking", "/reception" })
public class AppointmentServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String path = req.getServletPath();
		if (!"/booking".equals(path)) {
			resp.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED); // 405
			return;
		}

		req.setCharacterEncoding("UTF-8");

		String firstName = req.getParameter("firstName");
		String middleName = req.getParameter("middleName");
		String lastName = req.getParameter("lastName");
		String phone = req.getParameter("phone"); 
		String dateStr = req.getParameter("date");
		String timeStr = req.getParameter("time");
		String note = req.getParameter("note");

		HttpSession session = req.getSession(false);
		Integer userId = null;
		if (session != null) {
			userId = (Integer) session.getAttribute("userId");
		}

		LocalDate apDate = LocalDate.parse(dateStr);
		LocalTime apTime = LocalTime.parse(timeStr);

		try (Connection conn = DatabaseConnection.getConnection()) {
			conn.setAutoCommit(false);

			CustomerDAO customerDAO = new CustomerDAO(conn);
			Customer customer = customerDAO.findCustomerByUserId(userId);
			if (!customer.getPhone().equals(phone)) {
				customerDAO.updateUserPhone(userId, phone);
			}

			PersonNameDAO personNameDAO = new PersonNameDAO(conn);
			PersonName personName = personNameDAO.getPersonNameByUserId(userId);

			if (!personName.getFirstName().equals(firstName) || !personName.getMiddleName().equals(middleName)
					|| !personName.getLastName().equals(lastName)) {
				PersonName tmp = new PersonName(firstName, middleName, lastName);
				tmp.setId(personName.getId());
				personNameDAO.updatePersonName(tmp);
			}

			AppointmentDAO apDAO = new AppointmentDAO(conn);
			Appointment a = new Appointment();
			a.setAppointmentCode(genCode());
			a.setAppointmentDate(apDate);
			a.setAppointmentTime(apTime);
			a.setCreatedDate(LocalDateTime.now());
			a.setStatus("PENDING");
			a.setVehicleId(null);
			a.setCustomerId(customer.getId());
			a.setNote(note);

			apDAO.createAppointment(a);

			conn.commit();

			ServletUtil.forwardSuccess(req, resp, "Booking created! Code: " + a.getAppointmentCode(),
					req.getContextPath() + "/index.jsp?view=customer");

		} catch (SQLException e) {
			throw new ServletException(e);
		}
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		HttpSession sess = req.getSession(false);
		String role = (sess != null) ? (String) sess.getAttribute("role") : null;

		if (role == null) {
			resp.sendRedirect("login.jsp");
			return;
		}

		String path = req.getServletPath(); // "/booking" hoặc "/reception"

		try (Connection conn = DatabaseConnection.getConnection()) {

			if ("/reception".equals(path)) {
				// === STAFF xem danh sách appointment (Bước 1) ===
				if (!"STAFF".equalsIgnoreCase(role)) {
					resp.sendRedirect("index.jsp?view=customer");
					return;
				}
				AppointmentDAO dao = new AppointmentDAO(conn);
				List<Appointment> list = dao.getAllAppointmentsWithCustomer(); // lấy tất cả như bạn muốn
				req.setAttribute("appointments", list);
				req.getRequestDispatcher("/viewVehicleReception.jsp").forward(req, resp);
				return;
			}

			if ("/booking".equals(path)) {
				// === CUSTOMER — nếu muốn GET hiển thị form booking ===
				if (!"CUSTOMER".equalsIgnoreCase(role)) {
					resp.sendRedirect("index.jsp?view=staff");
					return;
				}
				// Tùy bạn: nếu form là booking.jsp thì redirect thẳng
				resp.sendRedirect("booking.jsp");
				return;
			}

			// Fallback
			resp.sendRedirect("index.jsp");
		} catch (Exception e) {
			throw new ServletException(e);
		}
	}

	private String genCode() {
		String ymd = java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.BASIC_ISO_DATE);
		String rnd = String.valueOf((int) (Math.random() * 9000) + 1000);
		return "AP" + ymd + "-" + rnd;
	}

}
