package com.garaman.dao;

import com.garaman.model.Customer;
import java.sql.*;

public class CustomerDAO {
    private final Connection conn;
    public CustomerDAO(Connection conn){ this.conn = conn; }

    public Integer findUserIdByUsername(Integer userId) throws SQLException {
        final String sql = "SELECT user_id FROM tbl_customer WHERE username = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            if (userId == null) { return null; }
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return null;
    }

    public Customer findCustomerByUserId(Integer userId) throws SQLException {
        String sql = """
                     SELECT
                         u.phone, u.email, u.date_of_birth, u.address_id, u.person_name_id, u.id as user_id,
                         cus.id AS customer_id 
                     FROM tbl_user u
                     JOIN tbl_customer cus ON u.id = cus.user_id
                     WHERE u.id = ?
                     """;
                     
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    System.out.println("nulllllllll");
                    return null;
                }
                Customer customer = new Customer();
                customer.setPhone(rs.getString("phone"));
                customer.setEmail(rs.getString("email"));
                customer.setDateOfBirth(rs.getDate("date_of_birth").toLocalDate());
                customer.setAddressId(rs.getInt("address_id"));
                customer.setPersonNameId(rs.getInt("person_name_id"));
                customer.setUserId(rs.getInt("user_id"));
                customer.setId(rs.getInt("customer_id"));
                
                return customer;
            }
        }
    }

    public int addNewCustomer(Customer c) throws SQLException {
        String sql = "INSERT INTO tbl_customer (customer_code, user_id) VALUES (?, ?) RETURNING id";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getCustomerCode());
            if (c.getUserId() == null) ps.setNull(2, Types.BIGINT); else ps.setInt(2, c.getUserId());
            try (ResultSet rs = ps.executeQuery()) { if (rs.next()) return rs.getInt(1); }
        }
        throw new SQLException("Insert customer failed");
    }
    
    public void updateUserPhone(int userId, String newPhone) throws SQLException {
        String sql = "UPDATE tbl_user SET phone = ? WHERE id = ?";
        
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newPhone); 
            ps.setInt(2, userId);    
            ps.executeUpdate();
        }
    }
}
