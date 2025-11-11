package com.garaman.dao;

import com.garaman.model.SparePart;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SparePartDAO {
    private final Connection conn;

    public SparePartDAO(Connection conn) {
        this.conn = conn;
    }

    private SparePart map(ResultSet rs) throws SQLException {
        SparePart p = new SparePart();
        p.setId(rs.getInt("id"));
        p.setPartCode(rs.getString("part_code"));
        p.setName(rs.getString("name"));
        p.setQuantity(rs.getInt("quantity"));

        Object unitObj = rs.getObject("unit_price"); // cột unit_price hoặc price/unitPrice
        if (unitObj != null) {
            if (unitObj instanceof Number) {
                p.setUnitPrice(((Number) unitObj).floatValue());
            } else {
                p.setUnitPrice(Float.parseFloat(unitObj.toString()));
            }
        } else {
            p.setUnitPrice(null);
        }

        return p;
    }

    /** Lấy toàn bộ phụ tùng trong kho */
    public List<SparePart> getAllSparePart() throws SQLException {
        String sql = "SELECT id, part_code, name, quantity, unit_price " +
                     "FROM tbl_spare_part " +
                     "ORDER BY name ASC";

        List<SparePart> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(map(rs));
            }
        }
        return list;
    }

    /** Tìm theo tên hoặc part_code (LIKE) */
    public List<SparePart> searchByPartNameOrCode(String keyword) throws SQLException {
        String sql = "SELECT id, part_code, name, quantity, unit_price " +
                     "FROM tbl_spare_part " +
                     "WHERE LOWER(name) LIKE LOWER(?) " +
                     "   OR LOWER(part_code) LIKE LOWER(?) " +
                     "ORDER BY name ASC";

        List<SparePart> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            String like = "%" + keyword + "%";
            ps.setString(1, like);
            ps.setString(2, like);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(map(rs));
                }
            }
        }
        return list;
    }

    /** Thêm bản ghi spare_part_usage cho cuộc hẹn */
    public void addSparePartUsage(int appointmentId, int sparePartId, int quantity) throws SQLException {
        // giả sử bảng là tbl_spare_part_usage (id serial), có các cột:
        // appointment_id, spare_part_id, quantity
        String sql = "INSERT INTO tbl_spare_part_usage (appointment_id, spare_part_id, quantity) " +
                     "VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, appointmentId);
            ps.setInt(2, sparePartId);
            ps.setInt(3, quantity);
            ps.executeUpdate();
        }
    }
    
    public int countTotalPartTypes() throws SQLException {
        // Đổi từ SUM(quantity) thành COUNT(id)
        String sql = "SELECT COUNT(id) FROM tbl_spare_part";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }
}
