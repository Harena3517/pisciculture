package com.pisciculture.dao;

import com.pisciculture.model.Etang;
import com.pisciculture.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EtangDAO {

    public Etang findById(int id) throws SQLException {
        String sql = "SELECT * FROM t_etang WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToEtang(rs);
            }
        }
        return null;
    }

    public List<Etang> findAll() throws SQLException {
        List<Etang> etangs = new ArrayList<>();
        String sql = "SELECT * FROM t_etang ORDER BY nom";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                etangs.add(mapResultSetToEtang(rs));
            }
        }
        return etangs;
    }

    public void insert(Etang etang) throws SQLException {
        String sql = "INSERT INTO t_etang (nom, capacite) VALUES (?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, etang.getNom());
            stmt.setInt(2, etang.getCapacite());
            
            stmt.executeUpdate();
            
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                etang.setId(rs.getInt(1));
            }
        }
    }

    public void update(Etang etang) throws SQLException {
        String sql = "UPDATE t_etang SET nom = ?, capacite = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, etang.getNom());
            stmt.setInt(2, etang.getCapacite());
            stmt.setInt(3, etang.getId());
            
            stmt.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM t_etang WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    private Etang mapResultSetToEtang(ResultSet rs) throws SQLException {
        return new Etang(
            rs.getInt("id"),
            rs.getString("nom"),
            rs.getInt("capacite")
        );
    }
}
