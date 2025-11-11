package com.garaman.dao;
import java.sql.*;

import com.garaman.model.PersonName;

public class PersonNameDAO {
    private final Connection conn;
    public PersonNameDAO(Connection conn){ this.conn = conn; }
    public int addPersonName(PersonName p) throws SQLException {
        String sql = "INSERT INTO tbl_person_name (last_name, middle_name, first_name) VALUES (?,?,?) RETURNING id";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getLastName());
            ps.setString(2, p.getMiddleName());
            ps.setString(3, p.getFirstName());
            try (ResultSet rs = ps.executeQuery()) { if (rs.next()) return rs.getInt(1); }
        }
        throw new SQLException("Insert person name failed");
    }
    
    public PersonName getPersonNameByUserId(int userId) throws SQLException {
        String sql = """
                     SELECT
                         name.id AS person_name_id,
                         name.first_name,
                         name.middle_name,
                         name.last_name
                     FROM tbl_person_name name
                     JOIN tbl_user u ON name.id = u.person_name_id
                     WHERE u.id = ?
                     """;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                
                PersonName pn = new PersonName();
                // 2. Dùng đúng tên cột/bí danh
                pn.setFirstName(rs.getString("first_name"));
                pn.setMiddleName(rs.getString("middle_name"));
                pn.setLastName(rs.getString("last_name"));
                pn.setId(rs.getInt("person_name_id"));
                return pn;
            }
        }
    }
    
    public void updatePersonName(PersonName p) throws SQLException {
    	String sql = """
    			UPDATE tbl_person_name 
    			SET first_name = ?, middle_name = ?, last_name = ? 
    			WHERE id = ?
    			""";
    	try (PreparedStatement ps = conn.prepareStatement(sql)) {
    		ps.setString(1, p.getFirstName());
    		ps.setString(2, p.getMiddleName());
    		ps.setString(3, p.getLastName());
    		ps.setInt(4, p.getId());
    		ps.executeUpdate();
    	}
    }
}

