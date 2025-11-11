package com.garaman.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TechnicianAssignmentDAO {
    private final Connection conn;

    public TechnicianAssignmentDAO(Connection conn) {
        this.conn = conn;
    }

    public void assignTechnicianToAppointment(int appointmentId, int technicianId) throws SQLException {
        String sql = "INSERT INTO tbl_technician_assignment (appointment_id, technician_id) " +
                     "VALUES (?, ?) " +
                     "ON CONFLICT (appointment_id, technician_id) DO NOTHING"; 
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, appointmentId);
            ps.setInt(2, technicianId);
            ps.executeUpdate();
        }
    }
    
    public void deleteTechnicianFromAppointment(int appointmentId, int technicianId) throws SQLException {
        String sql = "DELETE FROM tbl_technician_assignment " +
                     "WHERE appointment_id = ? AND technician_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, appointmentId);
            ps.setInt(2, technicianId);
            ps.executeUpdate();
        }
    }
}
