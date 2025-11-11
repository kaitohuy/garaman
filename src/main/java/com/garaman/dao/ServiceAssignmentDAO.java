package com.garaman.dao;

import com.garaman.model.ServiceAssignment;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServiceAssignmentDAO {
    private final Connection conn;
    public ServiceAssignmentDAO(Connection conn){ this.conn = conn; }

    public int insert(ServiceAssignment sa) throws SQLException {
        final String sql = """
            INSERT INTO tbl_service_assignment (date, service_id, appointment_id, technician_id)
            VALUES (?,?,?,?) RETURNING id
            """;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            if (sa.getDate() != null) ps.setDate(1, Date.valueOf(sa.getDate())); else ps.setNull(1, Types.DATE);
            ps.setInt(2, sa.getServiceId());
            ps.setInt(3, sa.getAppointmentId());
            if (sa.getTechnicianId() == null) ps.setNull(4, Types.INTEGER); else ps.setInt(4, sa.getTechnicianId());
            try (ResultSet rs = ps.executeQuery()) { if (rs.next()) return rs.getInt(1); }
        }
        throw new SQLException("Insert service_assignment failed");
    }

    public boolean assignTechnician(int serviceAssignmentId, int techId) throws SQLException {
        final String sql = "UPDATE tbl_service_assignment SET technician_id = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, techId);
            ps.setInt(2, serviceAssignmentId);
            return ps.executeUpdate() > 0;
        }
    }

    public List<ServiceAssignment> findAll() throws SQLException {
        final String sql = "SELECT id, date, service_id, appointment_id, technician_id FROM tbl_service_assignment ORDER BY id DESC";
        List<ServiceAssignment> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ServiceAssignment sa = new ServiceAssignment();
                sa.setId(rs.getInt("id"));
                Date d = rs.getDate("date");
                if (d != null) sa.setDate(d.toLocalDate());
                sa.setServiceId(rs.getInt("service_id"));
                sa.setAppointmentId(rs.getInt("appointment_id"));
                sa.setTechnicianId((Integer) rs.getObject("technician_id"));
                list.add(sa);
            }
        }
        return list;
    }
    
    public List<ServiceAssignment> findByAppointmentId(int appointmentId) throws SQLException {
        String sql =
            "SELECT sa.id AS service_assignment_id, sa.date, sa.service_id, sa.appointment_id, sa.technician_id, " +
            "       s.name AS service_name, s.description AS service_description, s.price AS service_price " +
            "FROM tbl_service_assignment sa " +
            "JOIN tbl_service s ON sa.service_id = s.id " +
            "WHERE sa.appointment_id = ? " +
            "ORDER BY sa.id ASC";

        List<ServiceAssignment> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, appointmentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ServiceAssignment sa = new ServiceAssignment();
                    sa.setId(rs.getInt("service_assignment_id"));
                    Date d = rs.getDate("date");
                    if (d != null) sa.setDate(d.toLocalDate());
                    sa.setServiceId(rs.getInt("service_id"));
                    sa.setAppointmentId(rs.getInt("appointment_id"));
                    sa.setTechnicianId((Integer) rs.getObject("technician_id"));

                    // fill view-only fields
                    sa.setServiceName(rs.getString("service_name"));
                    sa.setServiceDescription(rs.getString("service_description"));
                    sa.setServicePrice(rs.getObject("service_price") != null
                            ? rs.getFloat("service_price")
                            : null);

                    list.add(sa);
                }
            }
        }
        return list;
    }
    
    public void deleteServiceFromAppointment(int appointmentId, int serviceId) throws SQLException {
        // Nếu bảng bạn có khóa riêng (id) thì đổi điều kiện WHERE cho phù hợp
        String sql = "DELETE FROM tbl_service_assignment " +
                     "WHERE appointment_id = ? AND service_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, appointmentId);
            ps.setInt(2, serviceId);
            ps.executeUpdate();
        }
    }
}
