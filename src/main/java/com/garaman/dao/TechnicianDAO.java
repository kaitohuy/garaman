package com.garaman.dao;

import com.garaman.model.Technician;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TechnicianDAO {
	private final Connection conn;

	public TechnicianDAO(Connection conn) {
		this.conn = conn;
	}

	public boolean isAvailable(int technicianId, LocalDateTime dt) throws SQLException {
		final String sql = "SELECT COUNT(*) FROM tbl_service_assignment WHERE technician_id = ? AND date = ?";
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, technicianId);
			ps.setDate(2, Date.valueOf(dt.toLocalDate()));
			try (ResultSet rs = ps.executeQuery()) {
				rs.next();
				return rs.getInt(1) == 0;
			}
		}
	}

	public int addNewTechnician(Technician technician) throws SQLException {
		String sql = "INSERT INTO tbl_technician (specialization, staff_id) VALUES (?, ?) RETURNING id;";
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, technician.getSpecialization());
			ps.setInt(2, technician.getStaffId());
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return rs.getInt(1);
				}
			}
		}
		throw new SQLException("Fail add Technician!");
	}

	public List<Technician> findAll() throws SQLException {
		final String sql = """
				SELECT t.id AS tech_id, t.specialization, s.id AS staff_id, s.staff_code, s.position, s.user_id
				FROM tbl_technician t
				JOIN tbl_staff s ON s.id = t.staff_id
				ORDER BY t.id DESC
				""";
		List<Technician> list = new ArrayList<>();
		try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				Technician x = new Technician();
				x.setId(rs.getInt("tech_id"));
				x.setSpecialization(rs.getString("specialization"));
				x.setStaffId(rs.getInt("staff_id"));
				list.add(x);
			}
		}
		return list;
	}

	private Technician map(ResultSet rs) throws SQLException {
		Technician t = new Technician();
		t.setId(rs.getInt("tech_id"));
		t.setSpecialization(rs.getString("specialization"));
		t.setStaffId(rs.getInt("staff_id"));

		// gắn thêm thuộc tính tạm thời (không có trong model)
		t.setFullName(rs.getString("full_name"));
		return t;
	}

	/** Lấy toàn bộ technician, join name */
	public List<Technician> getAllTechnicians() throws SQLException {
		String sql = """
				    SELECT t.id AS tech_id, t.specialization, t.staff_id,
				           CONCAT(p.last_name, ' ',
				                  COALESCE(p.middle_name, ''),
				                  CASE WHEN p.middle_name IS NULL THEN '' ELSE ' ' END,
				                  p.first_name) AS full_name
				    FROM tbl_technician t
				    JOIN tbl_staff s ON t.staff_id = s.id
				    JOIN tbl_user u ON s.user_id = u.id
				    JOIN tbl_person_name p ON u.person_name_id = p.id
				    ORDER BY p.last_name, p.first_name
				""";

		List<Technician> list = new ArrayList<>();
		try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
			while (rs.next())
				list.add(map(rs));
		}
		return list;
	}

	/** Tìm technician theo tên hoặc specialization */
	public List<Technician> searchTechnicians(String keyword) throws SQLException {
		String sql = """
				    SELECT t.id AS tech_id, t.specialization, t.staff_id,
				           CONCAT(p.last_name, ' ',
				                  COALESCE(p.middle_name, ''),
				                  CASE WHEN p.middle_name IS NULL THEN '' ELSE ' ' END,
				                  p.first_name) AS full_name
				    FROM tbl_technician t
				    JOIN tbl_staff s ON t.staff_id = s.id
				    JOIN tbl_user u ON s.user_id = u.id
				    JOIN tbl_person_name p ON u.person_name_id = p.id
				    WHERE LOWER(p.first_name) LIKE LOWER(?)
				       OR LOWER(p.last_name) LIKE LOWER(?)
				       OR LOWER(p.middle_name) LIKE LOWER(?)
				       OR LOWER(t.specialization) LIKE LOWER(?)
				    ORDER BY p.last_name, p.first_name
				""";

		List<Technician> list = new ArrayList<>();
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			String like = "%" + keyword + "%";
			for (int i = 1; i <= 4; i++)
				ps.setString(i, like);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next())
					list.add(map(rs));
			}
		}
		return list;
	}
	
	public List<Technician> getTechniciansByAppointment(int appointmentId) throws SQLException {
	    String sql = """
	        SELECT t.id AS tech_id, t.specialization,
	               CONCAT(p.last_name, ' ', COALESCE(p.middle_name, ''), ' ', p.first_name) AS full_name
	        FROM tbl_technician_assignment ta
	        JOIN tbl_technician t ON ta.technician_id = t.id
	        JOIN tbl_staff s ON t.staff_id = s.id
	        JOIN tbl_user u ON s.user_id = u.id
	        JOIN tbl_person_name p ON u.person_name_id = p.id
	        WHERE ta.appointment_id = ?
	        ORDER BY p.last_name, p.first_name
	    """;

	    List<Technician> list = new ArrayList<>();
	    try (PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setInt(1, appointmentId);
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                Technician t = new Technician();
	                t.setId(rs.getInt("tech_id"));
	                t.setSpecialization(rs.getString("specialization"));
	                t.setFullName(rs.getString("full_name"));
	                list.add(t);
	            }
	        }
	    }
	    return list;
	}
}
