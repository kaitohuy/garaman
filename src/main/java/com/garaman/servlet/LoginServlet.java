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

import org.mindrot.jbcrypt.BCrypt;

import com.garaman.dao.AccountDAO;
import com.garaman.dao.CustomerDAO;
import com.garaman.dao.UserDAO;
import com.garaman.database.DatabaseConnection;
import com.garaman.model.Account;
import com.garaman.model.Customer;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String username = req.getParameter("username").trim();
		String password = req.getParameter("password").trim();
		String role = req.getParameter("role");
		
		try (Connection conn = DatabaseConnection.getConnection()) {
			AccountDAO accountDAO = new AccountDAO(conn);
			Account account = accountDAO.getAccountByUsername(username);
			
			if (account != null) {
				int accountId = account.getId();
				UserDAO userDAO = new UserDAO(conn);
				int userId = userDAO.getUserIdByAccount(accountId);
				
				String hashPassDB = account.getPassword();
				if(BCrypt.checkpw(password, hashPassDB)) {
					String des = "";
					if(role.equals("CUSTOMER")) {
						des = "index.jsp?view=customer";
					}else {
						des = "index.jsp?view=staff";
					}
					HttpSession session = req.getSession();
					session.setAttribute("username", username);
					session.setAttribute("role", role);
					session.setAttribute("userId", userId);
					System.out.println("userId: " + userId);
					ServletUtil.forwardSuccess(req, resp, "Successful Login As CUSTOMER!", des);
				}else {
					ServletUtil.forwardError(req, resp, "Wrong password! Please Try Again!", "login.jsp");
				}
			}else {
				ServletUtil.forwardError(req, resp, "Wrong username! Please Try Again!", "login.jsp");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
