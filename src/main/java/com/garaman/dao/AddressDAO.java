package com.garaman.dao;
import java.sql.*;

import com.garaman.model.Address;

public class AddressDAO {
    private final Connection conn;
    public AddressDAO(Connection conn){ this.conn = conn; }
    
    public int addAddress(Address a) throws SQLException {
        String sql = "INSERT INTO tbl_address (street_number, street_name, ward, city, province) VALUES (?,?,?,?,?) RETURNING id";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getStreetNumber());
            ps.setString(2, a.getStreetName());
            ps.setString(3, a.getWard());
            ps.setString(4, a.getCity());
            ps.setString(5, a.getProvince());
            try (ResultSet rs = ps.executeQuery()) { if (rs.next()) return rs.getInt(1); }
        }
        throw new SQLException("Insert address failed");
    }
}
