package com.pisciculture.dao;

import com.pisciculture.model.Poisson;
import com.pisciculture.model.Race;
import com.pisciculture.util.DatabaseConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PoissonDAO {
    private RaceDAO raceDAO = new RaceDAO();

    public Poisson findById(int id) throws SQLException {
        String sql = "SELECT * FROM t_poisson WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToPoisson(rs);
            }
        }
        return null;
    }

    public List<Poisson> findByEtang(int idEtang) throws SQLException {
        List<Poisson> poissons = new ArrayList<>();
        String sql = "SELECT * FROM t_poisson WHERE id_etang = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, idEtang);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                poissons.add(mapResultSetToPoisson(rs));
            }
        }
        return poissons;
    }

    public List<Poisson> findAll() throws SQLException {
        List<Poisson> poissons = new ArrayList<>();
        String sql = "SELECT * FROM t_poisson";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                poissons.add(mapResultSetToPoisson(rs));
            }
        }
        return poissons;
    }

    public List<Poisson> findByDateEntreeAvant(LocalDate date) throws SQLException {
        List<Poisson> poissons = new ArrayList<>();
        String sql = "SELECT p.* FROM t_poisson p " +
                     "INNER JOIN t_date_entree de ON p.id = de.id_poisson " +
                     "WHERE de.date_entree <= ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setDate(1, Date.valueOf(date));
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                poissons.add(mapResultSetToPoisson(rs));
            }
        }
        return poissons;
    }

    public void insert(Poisson poisson) throws SQLException {
        String sql = "INSERT INTO t_poisson (nom, id_race, poid_initial, id_etang) " +
                     "VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, poisson.getNom());
            stmt.setInt(2, poisson.getIdRace());
            stmt.setDouble(3, poisson.getPoidInitial());
            stmt.setInt(4, poisson.getIdEtang());
            
            stmt.executeUpdate();
            
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                poisson.setId(rs.getInt(1));
            }
        }
    }

    private Poisson mapResultSetToPoisson(ResultSet rs) throws SQLException {
        Poisson poisson = new Poisson(
            rs.getInt("id"),
            rs.getString("nom"),
            rs.getInt("id_race"),
            rs.getDouble("poid_initial"),
            rs.getInt("id_etang")
        );
        
        // Charger la race associée
        Race race = raceDAO.findById(poisson.getIdRace());
        poisson.setRace(race);
        
        return poisson;
    }
}
