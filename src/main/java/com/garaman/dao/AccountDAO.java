package com.garaman.dao;
import java.sql.*;
import com.garaman.model.Account;

public class AccountDAO {
    private final Connection conn;
    public AccountDAO(Connection conn) { this.conn = conn; }

    public boolean existsByUsername(String username) throws SQLException {
        String sql = "SELECT 1 FROM tbl_account WHERE username = ? LIMIT 1";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) { return rs.next(); }
        }
    }

    public int addAccount(Account acc) throws SQLException {
        String sql = "INSERT INTO tbl_account (username, password) VALUES (?,?) RETURNING id";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, acc.getUsername());
            ps.setString(2, acc.getPassword()); 
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        throw new SQLException("Insert account failed");
    }
    
    public Account getAccountByUsername(String username) throws SQLException {
        String sql = "SELECT * FROM tbl_account WHERE username = ? LIMIT 1";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Account acc = new Account();
                    acc.setId(rs.getInt("id"));
                    acc.setUsername(rs.getString("username"));
                    acc.setPassword(rs.getString("password"));
                    return acc;
                }
            }
        }
        return null;
    }
}
