package com.pisciculture.dao;

import com.pisciculture.model.DateEntree;
import com.pisciculture.util.DatabaseConnection;

import java.sql.*;
import java.time.LocalDate;

public class DateEntreeDAO {

    public DateEntree findByPoisson(int idPoisson) throws SQLException {
        String sql = "SELECT * FROM t_date_entree WHERE id_poisson = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, idPoisson);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToDateEntree(rs);
            }
        }
        return null;
    }

    public void insert(DateEntree dateEntree) throws SQLException {
        String sql = "INSERT INTO t_date_entree (id_poisson, date_entree) VALUES (?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setInt(1, dateEntree.getIdPoisson());
            stmt.setDate(2, Date.valueOf(dateEntree.getDateEntree()));
            
            stmt.executeUpdate();
            
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                dateEntree.setId(rs.getInt(1));
            }
        }
    }

    private DateEntree mapResultSetToDateEntree(ResultSet rs) throws SQLException {
        return new DateEntree(
            rs.getInt("id"),
            rs.getInt("id_poisson"),
            rs.getDate("date_entree").toLocalDate()
        );
    }
}
