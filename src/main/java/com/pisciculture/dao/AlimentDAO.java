package com.pisciculture.dao;

import com.pisciculture.model.Aliment;
import com.pisciculture.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlimentDAO {

    public Aliment findById(int id) throws SQLException {
        String sql = "SELECT * FROM t_aliment WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToAliment(rs);
            }
        }
        return null;
    }

    public List<Aliment> findAll() throws SQLException {
        List<Aliment> aliments = new ArrayList<>();
        String sql = "SELECT * FROM t_aliment";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                aliments.add(mapResultSetToAliment(rs));
            }
        }
        return aliments;
    }

    public void insert(Aliment aliment) throws SQLException {
        String sql = "INSERT INTO t_aliment (nom, prix_achat, pourcent_apport_proteine, pourcent_apport_glucide) " +
                     "VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, aliment.getNom());
            stmt.setDouble(2, aliment.getPrixAchat());
            stmt.setDouble(3, aliment.getPourcentApportProteine());
            stmt.setDouble(4, aliment.getPourcentApportGlucide());
            
            stmt.executeUpdate();
            
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                aliment.setId(rs.getInt(1));
            }
        }
    }

    private Aliment mapResultSetToAliment(ResultSet rs) throws SQLException {
        return new Aliment(
            rs.getInt("id"),
            rs.getString("nom"),
            rs.getDouble("prix_achat"),
            rs.getDouble("pourcent_apport_proteine"),
            rs.getDouble("pourcent_apport_glucide")
        );
    }
}
