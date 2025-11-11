package com.garaman.servlet;

import com.garaman.dao.*;
import com.garaman.database.DatabaseConnection;
import com.garaman.model.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;
import java.sql.*;
import java.time.LocalDate;
import org.mindrot.jbcrypt.BCrypt; 

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        // Data form
        String role = request.getParameter("role");
        String username = request.getParameter("username").trim();
        String email = request.getParameter("email").trim();
        String password = request.getParameter("password").trim();
        String confirm = request.getParameter("confirmPassword").trim();

        String firstName = request.getParameter("firstName").trim();
        String middleName = request.getParameter("middleName").trim();
        String lastName = request.getParameter("lastName").trim();

        String phone = request.getParameter("phone").trim();
        String dobStr = request.getParameter("dateOfBirth").trim();

        String streetNumber = request.getParameter("streetNumber").trim();
        String streetName = request.getParameter("streetName").trim();
        String ward = request.getParameter("ward").trim();
        String city = request.getParameter("city").trim();
        String province = request.getParameter("province").trim();
        
        // staff
        String position = "";
        String specialization = "";
        if (role.equals("STAFF")) {
            position = request.getParameter("position").trim().toLowerCase();
            specialization = request.getParameter("specialization").trim().toLowerCase();
        }

        // Validate
        if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
        	ServletUtil.forwardError(request, response, "Please fill in username, email and password.", "register.jsp");
            return;
        }
        if (!password.equals(confirm)) {
        	ServletUtil.forwardError(request, response, "Passwords do not match.", "register.jsp");
            return;
        }

        LocalDate dob = null;
        try {
            if (!dobStr.isEmpty()) dob = LocalDate.parse(dobStr); // yyyy-MM-dd
        } catch (Exception e) {
        	ServletUtil.forwardError(request, response, "Invalid date of birth.", "register.jsp");
            return;
        }

        // Constructor Information User
        String hash = BCrypt.hashpw(password, BCrypt.gensalt(10));
        Account account = new Account(username, hash);

        PersonName pn = new PersonName(firstName, middleName, lastName);

        Address addr = new Address(streetNumber, streetName, ward, city, province);

        User user = new User();
        user.setDateOfBirth(dob);
        user.setPhone(phone);
        user.setEmail(email);

        Connection conn = null;
        try {
        	conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false);
            // DAO
            AccountDAO accountDAO = new AccountDAO(conn);
            PersonNameDAO personNameDAO = new PersonNameDAO(conn);
            AddressDAO addressDAO = new AddressDAO(conn);
            UserDAO userDAO = new UserDAO(conn);
            StaffDAO staffDAO = new StaffDAO(conn);
            CustomerDAO customerDAO = new CustomerDAO(conn);
               
            // validate username
            if (accountDAO.existsByUsername(username)) {
                ServletUtil.forwardError(request, response, "Username already exists.", "register.jsp");
                return;
            }

            int accountId    = accountDAO.addAccount(account);      
            int personNameId = personNameDAO.addPersonName(pn);     
            int addressId    = addressDAO.addAddress(addr);         

            user.setAccountId(accountId);
            user.setPersonNameId(personNameId);
            user.setAddressId(addressId);
            int userId = userDAO.addUser(user);                     

            if ("STAFF".equalsIgnoreCase(role)) {            
                Staff staff = new Staff();
                staff.setUserId(userId);
                staff.setStaffCode(genCode(username, "STAFF"));
                staff.setPosition(position);
                int staffId = staffDAO.addStaff(staff);
                
                if(position.equals("technician")) {
                	TechnicianDAO technicianDAO = new TechnicianDAO(conn);
                	Technician technician = new Technician(specialization, staffId);
                	technicianDAO.addNewTechnician(technician);
                }else if(position.equals("salesstaff")) {
                	SalesStaffDAO salesStaffDAO = new SalesStaffDAO(conn);
                	SalesStaff salesStaff = new SalesStaff(staffId);
                	salesStaffDAO.addNewSalesStaff(salesStaff);
                }
            } else {
                Customer customer = new Customer();
                customer.setUserId(userId);
                customer.setCustomerCode(genCode(username, "CUSTOMER"));
                customerDAO.addNewCustomer(customer);
            }
            
            ServletUtil.forwardSuccess(request, response, "Successful registion! Please login to continue.", "login.jsp");
        } catch (Exception e) {
            safeRollback(conn);
            e.printStackTrace();
            ServletUtil.forwardError(request, response, "Server error during registration. Please try again.", "register.jsp");
        } finally {
            safeClose(conn);
        }
    }

    private static void safeRollback(Connection c) {
        if (c != null) try { c.rollback(); } catch (SQLException ignore) {}
    }

    private static void safeClose(Connection c) {
        if (c != null) try { c.setAutoCommit(true); c.close(); } catch (SQLException ignore) {}
    }

    private static String genCode(String username, String role) {
        String u = username.toUpperCase();
        u = (u.length() >= 4) ? u.substring(0,4) : String.format("%-4s", u).replace(' ', 'X');
        int rnd = (int)(System.currentTimeMillis() % 10000);
        String formatCode = "";
        if (role.equals("CUSTOMER")) {
        	formatCode = "CUS-%s-%04d";
        }else {
        	formatCode = "STAFF-%s-%04d";
        }
        return String.format(formatCode, u, rnd);
    }
}
