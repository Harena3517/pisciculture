package com.pisciculture.service;

import com.pisciculture.model.Apport;
import com.pisciculture.util.DatabaseConnection;

import java.sql.*;
import java.time.LocalDate;

public class ResteNutrimentService {

    /**
     * Récupère les restes de nutriments d'un étang
     */
    public Apport getRestesEtang(int idEtang) throws SQLException {
        String sql = "SELECT proteine_reste, glucide_reste FROM t_reste_nutriment WHERE id_etang = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, idEtang);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return new Apport(
                    rs.getDouble("proteine_reste"),
                    rs.getDouble("glucide_reste")
                );
            }
        }
        return new Apport(0, 0);
    }

    /**
     * Met à jour les restes de nutriments d'un étang
     */
    public void updateRestesEtang(int idEtang, Apport restes, LocalDate date) throws SQLException {
        String sql = "INSERT INTO t_reste_nutriment (id_etang, proteine_reste, glucide_reste, date_maj) " +
                     "VALUES (?, ?, ?, ?) " +
                     "ON CONFLICT (id_etang) " +
                     "DO UPDATE SET proteine_reste = EXCLUDED.proteine_reste, " +
                     "glucide_reste = EXCLUDED.glucide_reste, " +
                     "date_maj = EXCLUDED.date_maj";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, idEtang);
            stmt.setDouble(2, restes.getProteine());
            stmt.setDouble(3, restes.getGlucide());
            stmt.setDate(4, Date.valueOf(date));
            
            stmt.executeUpdate();
        }
    }

    /**
     * Ajoute les restes précédents à l'apport total
     */
    public Apport ajouterRestes(Apport apportActuel, Apport restes) {
        return new Apport(
            apportActuel.getProteine() + restes.getProteine(),
            apportActuel.getGlucide() + restes.getGlucide()
        );
    }

    /**
     * Réinitialise les restes d'un étang à zéro
     */
    public void reinitialiserRestes(int idEtang, LocalDate date) throws SQLException {
        updateRestesEtang(idEtang, new Apport(0, 0), date);
    }
}
