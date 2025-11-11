package com.garaman.dao;

import com.garaman.model.Appointment;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDAO {
    private final Connection conn;

    public AppointmentDAO(Connection conn){ this.conn = conn; }

//    public List<Appointment> getAllAppointments() throws SQLException {
//        String sql = "SELECT * FROM tbl_appointment ORDER BY id DESC;";
//        List<Appointment> list = new ArrayList<>();
//        try (PreparedStatement ps = conn.prepareStatement(sql);
//             ResultSet rs = ps.executeQuery()) {
//            while (rs.next()) list.add(map(rs));
//        }
//        return list;
//    }

    public List<Appointment> getAllAppointmentsWithCustomer() throws SQLException {
        String sql =
            "SELECT a.id, a.appointment_code, a.appointment_date, a.appointment_time, " +
            "       a.created_date, a.status, a.vehicle_id, a.customer_id, a.note, " +
            "       u.phone AS user_phone, pn.first_name, pn.middle_name, pn.last_name " +
            "FROM tbl_appointment a " +
            "LEFT JOIN tbl_customer c ON a.customer_id = c.id " +
            "LEFT JOIN tbl_user u      ON c.user_id = u.id " +
            "LEFT JOIN tbl_person_name pn ON u.person_name_id = pn.id " +
            "ORDER BY a.id";

        List<Appointment> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapWithCustomer(rs));
        }
        return list;
    }

    public boolean confirmReception(int appointmentId) throws SQLException {
        String sql = "UPDATE tbl_appointment SET status = 'CONFIRMED' WHERE id = ?"; // FIX table name
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, appointmentId);
            return ps.executeUpdate() > 0;
        }
    }

    public List<Appointment> findByKeyWord(String key) throws SQLException {
        String sql = "SELECT * FROM tbl_appointment WHERE LOWER(appointment_code) LIKE LOWER(?) ORDER BY id DESC";
        List<Appointment> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + key + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        }
        return list;
    }

	public int createAppointment(Appointment a) throws SQLException {
	    String sql = "INSERT INTO tbl_appointment " +
	                 "(appointment_code, appointment_date, appointment_time, created_date, " +
	                 " status, vehicle_id, customer_id, note) " +
	                 "VALUES (?,?,?,?,?,?,?,?) RETURNING id";
	    try (PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setString(1, a.getAppointmentCode());
	
	        if (a.getAppointmentDate() != null) ps.setDate(2, Date.valueOf(a.getAppointmentDate()));
	        else ps.setNull(2, Types.DATE);
	
	        if (a.getAppointmentTime() != null) ps.setTime(3, Time.valueOf(a.getAppointmentTime()));
	        else ps.setNull(3, Types.TIME);
	
	        if (a.getCreatedDate() != null) ps.setTimestamp(4, Timestamp.valueOf(a.getCreatedDate()));
	        else ps.setNull(4, Types.TIMESTAMP);
	
	        ps.setString(5, a.getStatus());
	
	        if (a.getVehicleId() != null) ps.setInt(6, a.getVehicleId());
	        else ps.setNull(6, Types.INTEGER);
	
	        if (a.getCustomerId() != null) ps.setInt(7, a.getCustomerId());
	        else ps.setNull(7, Types.INTEGER);
	
	        ps.setString(8, a.getNote());
	
	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {
	                int id = rs.getInt(1);
	                a.setId(id);
	                return id;
	            }
	        }
	    }
	    return 0;
	}

	private Appointment map(ResultSet rs) throws SQLException {
	    Appointment a = new Appointment();

	    // id là NOT NULL → lấy int trực tiếp
	    a.setId(rs.getInt("id"));

	    a.setAppointmentCode(rs.getString("appointment_code"));

	    java.sql.Date d = rs.getDate("appointment_date");
	    if (d != null) a.setAppointmentDate(d.toLocalDate());

	    java.sql.Time t = rs.getTime("appointment_time");
	    if (t != null) a.setAppointmentTime(t.toLocalTime());

	    java.sql.Timestamp cts = rs.getTimestamp("created_date");
	    if (cts != null) a.setCreatedDate(cts.toLocalDateTime());

	    a.setStatus(rs.getString("status"));

	    // 🔧 các FK có thể null và có thể là Long/BigDecimal → dùng Number.intValue()
	    a.setVehicleId(getNullableInt(rs, "vehicle_id"));
	    a.setCustomerId(getNullableInt(rs, "customer_id"));

	    a.setNote(rs.getString("note"));

	    // ❌ KHÔNG set serviceAssignmentId / sparePartUsageId vì bạn đã chuyển sang 1-n (list)
	    return a;
	}

	/** Trả về Integer null-safe, hỗ trợ driver trả Long/BigDecimal/... */
	private Integer getNullableInt(ResultSet rs, String column) throws SQLException {
	    Object val = rs.getObject(column);
	    if (val == null) return null;
	    if (val instanceof Number) return ((Number) val).intValue();
	    // Phòng xa: nếu driver trả về kiểu khác (String v.v.)
	    String s = val.toString();
	    return (s.isEmpty()) ? null : Integer.valueOf(s);
	}
	
	private Appointment mapWithCustomer(ResultSet rs) throws SQLException {
	    Appointment a = map(rs); // dùng mapper gốc để set các field cũ

	    // build full name (null-safe)
	    String fn = rs.getString("first_name");
	    String mn = rs.getString("middle_name");
	    String ln = rs.getString("last_name");
	    String fullName = (fn == null ? "" : fn) +
	                      (mn == null || mn.isBlank() ? "" : " " + mn) +
	                      (ln == null ? "" : " " + ln);
	    a.setCustomerName(fullName.trim().isEmpty() ? null : fullName.trim());

	    a.setCustomerPhone(rs.getString("user_phone"));
	    return a;
	}

	public int countTotalAppointments() throws SQLException {
	    String sql = "SELECT COUNT(*) FROM tbl_appointment";
	    try (PreparedStatement ps = conn.prepareStatement(sql);
	         ResultSet rs = ps.executeQuery()) {
	        if (rs.next()) {
	            return rs.getInt(1);
	        }
	    }
	    return 0;
	}

	public int countPendingAppointments() throws SQLException {
	    String sql = "SELECT COUNT(*) FROM tbl_appointment WHERE status = 'PENDING'";
	    try (PreparedStatement ps = conn.prepareStatement(sql);
	         ResultSet rs = ps.executeQuery()) {
	        if (rs.next()) {
	            return rs.getInt(1);
	        }
	    }
	    return 0;
	}
	
	public boolean updateStatus(int appointmentId, String newStatus) throws SQLException {
	    String sql = "UPDATE tbl_appointment SET status = ? WHERE id = ?";
	    try (PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setString(1, newStatus);
	        ps.setInt(2, appointmentId);
	        return ps.executeUpdate() > 0;
	    }
	}

	public String getCodeById(int id) throws SQLException {
	    final String sql = "SELECT appointment_code FROM tbl_appointment WHERE id = ?";
	    try (PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setInt(1, id);
	        try (ResultSet rs = ps.executeQuery()) {
	            return rs.next() ? rs.getString(1) : null;
	        }
	    }
	}
}
