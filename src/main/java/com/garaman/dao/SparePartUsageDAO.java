package com.garaman.dao;

import com.garaman.model.SparePartUsage;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SparePartUsageDAO {
    private final Connection conn;
    public SparePartUsageDAO(Connection conn){ this.conn = conn; }

    public int insert(SparePartUsage u) throws SQLException {
        final String sql = """
            INSERT INTO tbl_spare_part_usage (quantity, appointment_id, spare_part_id)
            VALUES (?,?,?) RETURNING id
            """;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, u.getQuantity());
            ps.setInt(2, u.getAppointmentId());
            ps.setInt(3, u.getSparePartId());
            try (ResultSet rs = ps.executeQuery()) { if (rs.next()) return rs.getInt(1); }
        }
        throw new SQLException("Insert spare_part_usage failed");
    }

    public int insertBatch(List<SparePartUsage> items) throws SQLException {
        final String sql = "INSERT INTO tbl_spare_part_usage (quantity, appointment_id, spare_part_id) VALUES (?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            conn.setAutoCommit(false);
            for (SparePartUsage u : items) {
                ps.setInt(1, u.getQuantity());
                ps.setInt(2, u.getAppointmentId());
                ps.setInt(3, u.getSparePartId());
                ps.addBatch();
            }
            int[] res = ps.executeBatch();
            conn.commit();
            int count = 0; for (int r : res) if (r >= 0) count++;
            return count;
        } catch (SQLException e) {
            try { conn.rollback(); } catch (SQLException ignore) {}
            throw e;
        } finally {
            try { conn.setAutoCommit(true); } catch (SQLException ignore) {}
        }
    }

    public List<SparePartUsage> findAll() throws SQLException {
        final String sql = "SELECT id, quantity, appointment_id, spare_part_id FROM tbl_spare_part_usage ORDER BY id DESC";
        List<SparePartUsage> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                SparePartUsage u = new SparePartUsage();
                u.setId(rs.getInt("id"));
                u.setQuantity(rs.getInt("quantity"));
                u.setAppointmentId(rs.getInt("appointment_id"));
                u.setSparePartId(rs.getInt("spare_part_id"));
                list.add(u);
            }
        }
        return list;
    }
    
    public List<SparePartUsage> findByAppointmentId(int appointmentId) throws SQLException {
        String sql =
            "SELECT spu.id AS usage_id, spu.quantity, spu.appointment_id, spu.spare_part_id, " +
            "       sp.name AS spare_part_name, sp.part_code, " +
            "       (spu.quantity * sp.unit_price) AS total_price " +
            "FROM tbl_spare_part_usage spu " +
            "JOIN tbl_spare_part sp ON spu.spare_part_id = sp.id " +
            "WHERE spu.appointment_id = ? " +
            "ORDER BY spu.id ASC";

        List<SparePartUsage> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, appointmentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    SparePartUsage u = new SparePartUsage();
                    u.setId(rs.getInt("usage_id"));
                    u.setQuantity(rs.getInt("quantity"));
                    u.setAppointmentId(rs.getInt("appointment_id"));
                    u.setSparePartId(rs.getInt("spare_part_id"));

                    // fill view-only fields
                    u.setSparePartName(rs.getString("spare_part_name"));
                    u.setPartCode(rs.getString("part_code"));
                    u.setTotalPrice(
                        rs.getObject("total_price") != null
                            ? rs.getFloat("total_price")
                            : null
                    );

                    list.add(u);
                }
            }
        }
        return list;
    }
    
    public void deleteSparePartFromAppointment(int appointmentId, int sparePartId) throws SQLException {
        String sql = "DELETE FROM tbl_spare_part_usage " +
                     "WHERE appointment_id = ? AND spare_part_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, appointmentId);
            ps.setInt(2, sparePartId);
            ps.executeUpdate();
        }
    }
}
