package com.garaman.dao;

import com.garaman.model.Staff;
import java.sql.*;

public class StaffDAO {
    private final Connection conn;
    public StaffDAO(Connection conn){ this.conn = conn; }
    
    public int addStaff(Staff s) throws SQLException {
        String sql = "INSERT INTO tbl_staff (staff_code, position, user_id) VALUES (?,?,?) RETURNING id";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getStaffCode());
            ps.setString(2, s.getPosition());
            if (s.getUserId() == null) ps.setNull(3, Types.INTEGER); else ps.setInt(3, s.getUserId());
            try (ResultSet rs = ps.executeQuery()) { if (rs.next()) return rs.getInt(1); }
        }
        throw new SQLException("Insert staff failed");
    }
}