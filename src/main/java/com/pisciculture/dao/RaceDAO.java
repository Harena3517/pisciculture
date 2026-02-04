package com.pisciculture.dao;

import com.pisciculture.model.Race;
import com.pisciculture.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RaceDAO {

    public Race findById(int id) throws SQLException {
        String sql = "SELECT * FROM t_race WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToRace(rs);
            }
        }
        return null;
    }

    public List<Race> findAll() throws SQLException {
        List<Race> races = new ArrayList<>();
        String sql = "SELECT * FROM t_race";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                races.add(mapResultSetToRace(rs));
            }
        }
        return races;
    }

    public void insert(Race race) throws SQLException {
        String sql = "INSERT INTO t_race (nom, prix_vente, prix_achat, poid_max, " +
                     "capacite_augmentation, besoin_proteine, besoin_glucide) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, race.getNom());
            stmt.setDouble(2, race.getPrixVente());
            stmt.setDouble(3, race.getPrixAchat());
            stmt.setDouble(4, race.getPoidMax());
            stmt.setDouble(5, race.getCapaciteAugmentation());
            stmt.setDouble(6, race.getBesoinProteine());
            stmt.setDouble(7, race.getBesoinGlucide());
            
            stmt.executeUpdate();
            
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                race.setId(rs.getInt(1));
            }
        }
    }

    private Race mapResultSetToRace(ResultSet rs) throws SQLException {
        return new Race(
            rs.getInt("id"),
            rs.getString("nom"),
            rs.getDouble("prix_vente"),
            rs.getDouble("prix_achat"),
            rs.getDouble("poid_max"),
            rs.getDouble("capacite_augmentation"),
            rs.getDouble("besoin_proteine"),
            rs.getDouble("besoin_glucide")
        );
    }
}
