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

import com.garaman.dao.CustomerDAO;
import com.garaman.dao.PersonNameDAO;
import com.garaman.database.DatabaseConnection;
import com.garaman.model.Customer;
import com.garaman.model.PersonName;

@WebServlet("/booking-form")
public class CustomerServlet extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		HttpSession session = req.getSession(false);
		Integer userId = null;
		if (session != null ) {
			userId = (Integer) session.getAttribute("userId");
		}
		
		try (Connection conn = DatabaseConnection.getConnection()) {
			PersonNameDAO personNameDAO = new PersonNameDAO(conn);
			PersonName personName = personNameDAO.getPersonNameByUserId(userId);

			CustomerDAO customerDAO = new CustomerDAO(conn);
			Customer customer = customerDAO.findCustomerByUserId(userId);

			req.setAttribute("customer", customer);
			req.setAttribute("personName", personName);
			
            req.getRequestDispatcher("viewBookingAppointment.jsp").forward(req, resp);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
