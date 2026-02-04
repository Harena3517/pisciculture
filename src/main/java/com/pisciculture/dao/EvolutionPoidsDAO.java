package com.pisciculture.dao;

import com.pisciculture.model.EvolutionPoids;
import com.pisciculture.model.Poisson;
import com.pisciculture.util.DatabaseConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EvolutionPoidsDAO {
    private PoissonDAO poissonDAO = new PoissonDAO();

    public EvolutionPoids findById(int id) throws SQLException {
        String sql = "SELECT * FROM t_evolution_poids WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToEvolutionPoids(rs);
            }
        }
        return null;
    }

    public EvolutionPoids findByPoissonAndDate(int idPoisson, LocalDate date) throws SQLException {
        String sql = "SELECT * FROM t_evolution_poids WHERE id_poisson = ? AND date_calcule = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, idPoisson);
            stmt.setDate(2, Date.valueOf(date));
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToEvolutionPoids(rs);
            }
        }
        return null;
    }

    public EvolutionPoids findDernierPoidsPoisson(int idPoisson, LocalDate dateMax) throws SQLException {
        String sql = "SELECT * FROM t_evolution_poids " +
                     "WHERE id_poisson = ? AND date_calcule <= ? " +
                     "ORDER BY date_calcule DESC LIMIT 1";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, idPoisson);
            stmt.setDate(2, Date.valueOf(dateMax));
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToEvolutionPoids(rs);
            }
        }
        return null;
    }

    public List<EvolutionPoids> findByPoisson(int idPoisson) throws SQLException {
        List<EvolutionPoids> evolutions = new ArrayList<>();
        String sql = "SELECT * FROM t_evolution_poids WHERE id_poisson = ? ORDER BY date_calcule";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, idPoisson);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                evolutions.add(mapResultSetToEvolutionPoids(rs));
            }
        }
        return evolutions;
    }

    public List<EvolutionPoids> findByEtang(int idEtang) throws SQLException {
        List<EvolutionPoids> evolutions = new ArrayList<>();
        String sql = "SELECT ep.* FROM t_evolution_poids ep " +
                     "INNER JOIN t_poisson p ON ep.id_poisson = p.id " +
                     "WHERE p.id_etang = ? " +
                     "ORDER BY ep.date_calcule, p.nom";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, idEtang);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                evolutions.add(mapResultSetToEvolutionPoids(rs));
            }
        }
        return evolutions;
    }

    public void insert(EvolutionPoids evolution) throws SQLException {
        String sql = "INSERT INTO t_evolution_poids (id_poisson, date_calcule, poids) " +
                     "VALUES (?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setInt(1, evolution.getIdPoisson());
            stmt.setDate(2, Date.valueOf(evolution.getDateCalcule()));
            stmt.setDouble(3, evolution.getPoids());
            
            stmt.executeUpdate();
            
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                evolution.setId(rs.getInt(1));
            }
        }
    }

    private EvolutionPoids mapResultSetToEvolutionPoids(ResultSet rs) throws SQLException {
        EvolutionPoids evolution = new EvolutionPoids(
            rs.getInt("id"),
            rs.getInt("id_poisson"),
            rs.getDate("date_calcule").toLocalDate(),
            rs.getDouble("poids")
        );
        
        // Charger le poisson associé
        try {
            Poisson poisson = poissonDAO.findById(evolution.getIdPoisson());
            evolution.setPoisson(poisson);
        } catch (SQLException e) {
            // En cas d'erreur, on continue sans le poisson
            evolution.setPoisson(null);
        }
        
        return evolution;
    }
}
