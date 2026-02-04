package com.pisciculture.dao;

import com.pisciculture.model.Aliment;
import com.pisciculture.model.Plat;
import com.pisciculture.util.DatabaseConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PlatDAO {
    private AlimentDAO alimentDAO = new AlimentDAO();

    public Plat findById(int id) throws SQLException {
        String sql = "SELECT * FROM t_plat WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToPlat(rs);
            }
        }
        return null;
    }

    public List<Plat> findByEtangAndDate(int idEtang, LocalDate date) throws SQLException {
        List<Plat> plats = new ArrayList<>();
        String sql = "SELECT p.* FROM t_plat p " +
                     "INNER JOIN t_plat_donne pd ON p.id = pd.id_plat " +
                     "WHERE pd.id_etang = ? AND pd.date_donne = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, idEtang);
            stmt.setDate(2, Date.valueOf(date));
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                plats.add(mapResultSetToPlat(rs));
            }
        }
        return plats;
    }

    public List<Plat> findAll() throws SQLException {
        List<Plat> plats = new ArrayList<>();
        String sql = "SELECT * FROM t_plat";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                plats.add(mapResultSetToPlat(rs));
            }
        }
        return plats;
    }

    public void insert(Plat plat) throws SQLException {
        String sql = "INSERT INTO t_plat (id_aliment, poids) VALUES (?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setInt(1, plat.getIdAliment());
            stmt.setDouble(2, plat.getPoids());
            
            stmt.executeUpdate();
            
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                plat.setId(rs.getInt(1));
            }
        }
    }

    public void insertPlatDonne(int idPlat, LocalDate date, int idEtang) throws SQLException {
        String sql = "INSERT INTO t_plat_donne (id_plat, date_donne, id_etang) VALUES (?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, idPlat);
            stmt.setDate(2, Date.valueOf(date));
            stmt.setInt(3, idEtang);
            
            stmt.executeUpdate();
        }
    }

    public double getPoidsTotalDisponible(int idAliment) throws SQLException {
        String sql = "SELECT COALESCE(SUM(poids), 0) as poids_total FROM t_plat WHERE id_aliment = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, idAliment);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getDouble("poids_total");
            }
        }
        return 0.0;
    }

    public void consommerPoids(int idAliment, double quantite) throws SQLException {
        // D'abord trouver un plat avec suffisamment de poids
        String findSql = "SELECT id, poids FROM t_plat WHERE id_aliment = ? AND poids >= ? ORDER BY id LIMIT 1";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement findStmt = conn.prepareStatement(findSql)) {
            
            findStmt.setInt(1, idAliment);
            findStmt.setDouble(2, quantite);
            ResultSet rs = findStmt.executeQuery();
            
            if (rs.next()) {
                int platId = rs.getInt("id");
                
                // Mettre à jour ce plat spécifique
                String updateSql = "UPDATE t_plat SET poids = poids - ? WHERE id = ?";
                try (PreparedStatement updateStmt = conn.prepareStatement(updateSql)) {
                    updateStmt.setDouble(1, quantite);
                    updateStmt.setInt(2, platId);
                    updateStmt.executeUpdate();
                }
            } else {
                throw new SQLException("Poids insuffisant pour l'aliment ID: " + idAliment);
            }
        }
    }

    private Plat mapResultSetToPlat(ResultSet rs) throws SQLException {
        Plat plat = new Plat(
            rs.getInt("id"),
            rs.getInt("id_aliment"),
            rs.getDouble("poids")
        );
        
        // Charger l'aliment associé
        Aliment aliment = alimentDAO.findById(plat.getIdAliment());
        plat.setAliment(aliment);
        
        return plat;
    }
}
