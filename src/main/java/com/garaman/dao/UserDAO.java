package com.garaman.dao;
import java.sql.*;

import com.garaman.model.User;

public class UserDAO {
    private final Connection conn;
    public UserDAO(Connection conn){ this.conn = conn; }
    
    public int addUser(User u) throws SQLException {
        String sql = "INSERT INTO tbl_user (date_of_birth, phone, email, person_name_id, account_id, address_id) " +
                     "VALUES (?,?,?,?,?,?) RETURNING id";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            if (u.getDateOfBirth() != null) ps.setDate(1, Date.valueOf(u.getDateOfBirth()));
            else ps.setNull(1, Types.DATE);
            ps.setString(2, u.getPhone());
            ps.setString(3, u.getEmail());
            if (u.getPersonNameId() == null) ps.setNull(4, Types.INTEGER); else ps.setInt(4, u.getPersonNameId());
            if (u.getAccountId() == null)    ps.setNull(5, Types.INTEGER); else ps.setInt(5, u.getAccountId());
            if (u.getAddressId() == null)    ps.setNull(6, Types.INTEGER); else ps.setInt(6, u.getAddressId());
            try (ResultSet rs = ps.executeQuery()) { if (rs.next()) return rs.getInt(1); }
        }
        throw new SQLException("Insert user failed");
    }
    
    public int getUserIdByAccount(int accountId) throws SQLException {
    	String sql = "SELECT id, account_id FROM tbl_user WHERE account_id = ?;";
    	try (PreparedStatement ps = conn.prepareStatement(sql)) {
    		ps.setInt(1, accountId);
    		try (ResultSet rs = ps.executeQuery()) {
    			if (!rs.next()) return 0;
    			return rs.getInt("id");
    		}
    	}
    }
}