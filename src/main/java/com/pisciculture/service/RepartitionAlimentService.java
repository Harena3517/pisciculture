package com.pisciculture.service;

import com.pisciculture.model.Apport;
import com.pisciculture.model.Plat;

import java.util.List;

public class RepartitionAlimentService {

    /**
     * Calcule l'apport total en protéines et glucides de tous les plats
     */
    public Apport calculerApportTotal(List<Plat> plats) {
        Apport apportTotal = new Apport();
        
        for (Plat plat : plats) {
            if (plat.getAliment() != null) {
                // Calcul : poids * (pourcentage / 100)
                // Exemple : 5000g * (10/100) = 500g de protéine
                double proteineApportee = plat.getPoids() * 
                    (plat.getAliment().getPourcentApportProteine() / 100.0);
                
                double glucideApporte = plat.getPoids() * 
                    (plat.getAliment().getPourcentApportGlucide() / 100.0);
                
                apportTotal.ajouterProteine(proteineApportee);
                apportTotal.ajouterGlucide(glucideApporte);
            }
        }
        
        return apportTotal;
    }

    /**
     * Répartit l'apport total entre les poissons actifs
     */
    public Apport repartirApportParPoisson(Apport apportTotal, int nbPoissonsActifs) {
        if (nbPoissonsActifs == 0) {
            return new Apport(0, 0);
        }
        
        double proteineParPoisson = apportTotal.getProteine() / nbPoissonsActifs;
        double glucideParPoisson = apportTotal.getGlucide() / nbPoissonsActifs;
        
        return new Apport(proteineParPoisson, glucideParPoisson);
    }

    /**
     * Calcule les restes de nutriments après distribution
     */
    public Apport calculerReste(Apport apportParPoisson, int nbPoissonsActifs, 
                                 double besoinProteine, double besoinGlucide) {
        // Calculer les unités utilisables
        int unitesProteine = (int)(apportParPoisson.getProteine() / besoinProteine);
        int unitesGlucide = (int)(apportParPoisson.getGlucide() / besoinGlucide);
        
        // Calculer ce qui a été consommé
        double proteineConsommee = unitesProteine * besoinProteine;
        double glucideConsomme = unitesGlucide * besoinGlucide;
        
        // Reste par poisson
        double resteProteineParPoisson = apportParPoisson.getProteine() - proteineConsommee;
        double resteGlucideParPoisson = apportParPoisson.getGlucide() - glucideConsomme;
        
        // Reste total
        double resteProteineTotal = resteProteineParPoisson * nbPoissonsActifs;
        double resteGlucideTotal = resteGlucideParPoisson * nbPoissonsActifs;
        
        return new Apport(resteProteineTotal, resteGlucideTotal);
    }
}
