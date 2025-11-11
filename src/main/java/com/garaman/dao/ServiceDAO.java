package com.garaman.dao;

import com.garaman.model.Service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServiceDAO {
    private final Connection conn;

    public ServiceDAO(Connection conn) {
        this.conn = conn;
    }

    private Service map(ResultSet rs) throws SQLException {
        Service s = new Service();
        s.setId(rs.getInt("id"));
        s.setServiceCode(rs.getString("service_code"));
        s.setName(rs.getString("name"));
        s.setDescription(rs.getString("description"));

        Object priceObj = rs.getObject("price"); // hoặc unit_price tuỳ db
        if (priceObj != null) {
            // model Service.price = Float
            if (priceObj instanceof Number) {
                s.setPrice(((Number)priceObj).floatValue());
            } else {
                s.setPrice(Float.parseFloat(priceObj.toString()));
            }
        }
        return s;
    }

    /** Lấy toàn bộ dịch vụ */
    public List<Service> getAllService() throws SQLException {
        String sql = "SELECT id, service_code, name, description, price FROM tbl_service ORDER BY name ASC";
        List<Service> result = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                result.add(map(rs));
            }
        }
        return result;
    }

    /** Tìm theo tên (case-insensitive, LIKE) */
    public List<Service> searchByServiceName(String keyword) throws SQLException {
        String sql = "SELECT id, service_code, name, description, price " +
                     "FROM tbl_service " +
                     "WHERE LOWER(name) LIKE LOWER(?) " +
                     "ORDER BY name ASC";
        List<Service> result = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    result.add(map(rs));
                }
            }
        }
        return result;
    }

    /** Thêm 1 record service_assignment cho 1 appointment */
    public void addServiceAssignment(int appointmentId, int serviceId) throws SQLException {
        // technician_id ban đầu có thể null
        String sql = "INSERT INTO tbl_service_assignment (appointment_id, service_id, date, technician_id) " +
                     "VALUES (?, ?, CURRENT_DATE, NULL)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, appointmentId);
            ps.setInt(2, serviceId);
            ps.executeUpdate();
        }
    }
}
