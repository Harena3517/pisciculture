package com.pisciculture.service;

import com.pisciculture.dao.AlimentDAO;
import com.pisciculture.dao.PlatDAO;
import com.pisciculture.dao.PoissonDAO;
import com.pisciculture.model.Aliment;
import com.pisciculture.model.Plat;
import com.pisciculture.model.Poisson;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import com.pisciculture.util.DatabaseConnection;

public class BilanService {
    private PoissonDAO poissonDAO = new PoissonDAO();
    private PoissonService poissonService = new PoissonService();
    private PlatDAO platDAO = new PlatDAO();
    private AlimentDAO alimentDAO = new AlimentDAO();

    /**
     * Calcule le coût d'achat de tous les poissons entrés avant ou à la date donnée
     */
    public double calculerCoutAchatPoissons(LocalDate date) throws SQLException {
        double coutTotal = 0;
        List<Poisson> poissons = poissonDAO.findByDateEntreeAvant(date);
        
        for (Poisson poisson : poissons) {
            // Coût = prix_achat de la race (prix par kg) * poids_initial (en grammes) / 1000
            double coutPoisson = (poisson.getRace().getPrixAchat() / 1000.0) * poisson.getPoidInitial();
            coutTotal += coutPoisson;
        }
        
        return coutTotal;
    }

    /**
     * Calcule le coût total des aliments donnés avant ou à la date donnée
     */
    public double calculerCoutAliments(LocalDate date) throws SQLException {
        double coutTotal = 0;
        
        String sql = "SELECT p.poids, a.prix_achat " +
                     "FROM t_plat p " +
                     "INNER JOIN t_plat_donne pd ON p.id = pd.id_plat " +
                     "INNER JOIN t_aliment a ON p.id_aliment = a.id " +
                     "WHERE pd.date_donne <= ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setDate(1, Date.valueOf(date));
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                double poids = rs.getDouble("poids");
                double prixAchat = rs.getDouble("prix_achat");
                
                // Coût = prix_achat (prix par kg) * poids (en grammes) / 1000
                double coutPlat = (prixAchat / 1000.0) * poids;
                coutTotal += coutPlat;
            }
        }
        
        return coutTotal;
    }

    /**
     * Calcule la valeur totale de tous les poissons à la date donnée
     * basée sur leur poids actuel
     */
    public double calculerValeurPoissons(LocalDate date) throws SQLException {
        double valeurTotale = 0;
        List<Poisson> poissons = poissonDAO.findByDateEntreeAvant(date);
        
        for (Poisson poisson : poissons) {
            // Récupérer le poids actuel du poisson
            double poidsActuel = poissonService.getPoidsActuelPoisson(poisson.getId(), date);
            
            // Valeur = prix_vente de la race (prix par kg) * poids_actuel (en grammes) / 1000
            double valeurPoisson = (poisson.getRace().getPrixVente() / 1000.0) * poidsActuel;
            valeurTotale += valeurPoisson;
        }
        
        return valeurTotale;
    }

    /**
     * Calcule le bénéfice à une date donnée
     * Bénéfice = Valeur des poissons - Coût d'achat - Coût des aliments
     */
    public double calculerBenefice(LocalDate date) throws SQLException {
        double valeurPoissons = calculerValeurPoissons(date);
        double coutAchatPoissons = calculerCoutAchatPoissons(date);
        double coutAliments = calculerCoutAliments(date);
        
        double benefice = valeurPoissons - coutAchatPoissons - coutAliments;
        
        System.out.println("\n=== BILAN FINANCIER AU " + date + " ===");
        System.out.println("Valeur des poissons:    " + String.format("%,.2f", valeurPoissons) + " Ar");
        System.out.println("Coût d'achat poissons: -" + String.format("%,.2f", coutAchatPoissons) + " Ar");
        System.out.println("Coût des aliments:     -" + String.format("%,.2f", coutAliments) + " Ar");
        System.out.println("----------------------------------------");
        System.out.println("BÉNÉFICE:               " + String.format("%,.2f", benefice) + " Ar");
        System.out.println("========================================\n");
        
        return benefice;
    }

    /**
     * Affiche un rapport détaillé du bilan
     */
    public void afficherRapportDetaille(LocalDate date) throws SQLException {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║         RAPPORT FINANCIER PISCICULTURE                    ║");
        System.out.println("║         Date: " + date + "                              ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");
        
        // Détails des poissons
        List<Poisson> poissons = poissonDAO.findByDateEntreeAvant(date);
        System.out.println("--- DÉTAIL DES POISSONS ---");
        System.out.printf("%-10s | %-10s | %-12s | %-12s | %-15s%n", 
                         "Nom", "Race", "Poids Init.", "Poids Actuel", "Valeur");
        System.out.println("-------------------------------------------------------------------");
        
        double valeurTotale = 0;
        for (Poisson poisson : poissons) {
            double poidsActuel = poissonService.getPoidsActuelPoisson(poisson.getId(), date);
            double valeur = (poisson.getRace().getPrixVente() / 1000.0) * poidsActuel;
            valeurTotale += valeur;
            
            System.out.printf("%-10s | %-10s | %9.2f g | %9.2f g | %12.2f Ar%n",
                            poisson.getNom(),
                            poisson.getRace().getNom(),
                            poisson.getPoidInitial(),
                            poidsActuel,
                            valeur);
        }
        System.out.println("-------------------------------------------------------------------");
        System.out.printf("TOTAL VALEUR: %,.2f Ar%n%n", valeurTotale);
        
        // Bilan final
        calculerBenefice(date);
    }
}
