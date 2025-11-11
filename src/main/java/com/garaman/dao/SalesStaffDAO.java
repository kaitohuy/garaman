package com.garaman.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.garaman.model.SalesStaff;

public class SalesStaffDAO {

	private final Connection conn;
	public SalesStaffDAO(Connection conn) {
		this.conn = conn;
	}
	
	public int addNewSalesStaff(SalesStaff salesStaff) throws SQLException {
		String sql = "INSERT INTO tbl_sales_staff (staff_id) VALUES (?) RETURNING id;";
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, salesStaff.getStaffId());
			try (ResultSet rs = ps.executeQuery()) {
				if(rs.next()) {
					return rs.getInt(1);
				}
			}
		}
		throw new SQLException("Insert salesstaff failed");
	}
}
