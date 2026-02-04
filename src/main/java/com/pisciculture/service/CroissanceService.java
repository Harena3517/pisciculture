package com.pisciculture.service;

import com.pisciculture.dao.EvolutionPoidsDAO;
import com.pisciculture.dao.PlatDAO;
import com.pisciculture.model.Apport;
import com.pisciculture.model.EvolutionPoids;
import com.pisciculture.model.Plat;
import com.pisciculture.model.Poisson;
import com.pisciculture.model.Race;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class CroissanceService {
    private PoissonService poissonService = new PoissonService();
    private RepartitionAlimentService repartitionService = new RepartitionAlimentService();
    private ResteNutrimentService resteService = new ResteNutrimentService();
    private PlatDAO platDAO = new PlatDAO();
    private EvolutionPoidsDAO evolutionPoidsDAO = new EvolutionPoidsDAO();

    /**
     * Récupère les plats donnés à un étang à une date précise
     */
    public List<Plat> getPlatsDonnes(int idEtang, LocalDate date) throws SQLException {
        return platDAO.findByEtangAndDate(idEtang, date);
    }

    /**
     * Calcule le nombre d'unités de protéines qu'un poisson peut utiliser
     */
    public int calculerUnitesProteine(double proteine, Race race) {
        return (int)(proteine / race.getBesoinProteine());
    }

    /**
     * Calcule le nombre d'unités de glucides qu'un poisson peut utiliser
     */
    public int calculerUnitesGlucide(double glucide, Race race) {
        return (int)(glucide / race.getBesoinGlucide());
    }

    /**
     * Calcule le gain de poids pour un nutriment donné
     * Formule : unités * (capaciteAugmentation / 2)
     */
    public double calculerGainParNutriment(int unites, Race race) {
        return unites * (race.getCapaciteAugmentation() / 2.0);
    }

    /**
     * Calcule l'augmentation totale de poids d'un poisson
     * selon les apports en protéines et glucides
     */
    public double calculerAugmentationPoisson(Poisson poisson, Apport apport) {
        Race race = poisson.getRace();
        
        // Calculer les unités utilisables
        int unitesProteine = calculerUnitesProteine(apport.getProteine(), race);
        int unitesGlucide = calculerUnitesGlucide(apport.getGlucide(), race);
        
        // Calculer les gains
        double gainProteine = calculerGainParNutriment(unitesProteine, race);
        double gainGlucide = calculerGainParNutriment(unitesGlucide, race);
        
        return gainProteine + gainGlucide;
    }

    /**
     * Calcule le poids final d'un poisson après augmentation
     * en respectant le poids maximum
     */
    public double calculerPoidsFinal(Poisson poisson, double augmentation, LocalDate date) throws SQLException {
        double poidsActuel = poissonService.getPoidsActuelPoisson(poisson.getId(), date);
        double poidsFinal = poidsActuel + augmentation;
        
        // Ne pas dépasser le poids maximum
        double poidMax = poisson.getRace().getPoidMax();
        if (poidsFinal > poidMax) {
            poidsFinal = poidMax;
        }
        
        return poidsFinal;
    }

    /**
     * Enregistre l'évolution du poids d'un poisson
     */
    public void enregistrerEvolution(Poisson poisson, LocalDate date, double poidsFinal) throws SQLException {
        EvolutionPoids evolution = new EvolutionPoids(
            0, 
            poisson.getId(), 
            date, 
            poidsFinal
        );
        
        evolutionPoidsDAO.insert(evolution);
    }

    /**
     * FONCTION PRINCIPALE : Calcule l'évolution de tous les poissons d'un étang à une date donnée
     */
    public void calculerEvolutionEtang(int idEtang, LocalDate date) throws SQLException {
        // 1. Récupérer tous les poissons de l'étang
        List<Poisson> poissons = poissonService.getPoissonsEtang(idEtang);
        
        // 2. Filtrer les poissons actifs (pas encore au poids max)
        List<Poisson> actifs = poissonService.getPoissonsActifs(poissons, date);
        
        // Si aucun poisson actif, on arrête
        if (actifs.isEmpty()) {
            System.out.println("Aucun poisson actif dans l'étang " + idEtang + " à la date " + date);
            return;
        }
        
        // 3. Récupérer les plats donnés à cette date
        List<Plat> plats = getPlatsDonnes(idEtang, date);
        
        if (plats.isEmpty()) {
            System.out.println("Aucun plat donné à l'étang " + idEtang + " à la date " + date);
            return;
        }
        
        // 4. Calculer l'apport total des plats
        Apport apportPlats = repartitionService.calculerApportTotal(plats);
        
        // 5. UTILISER SEULEMENT L'APPORT DU JOUR (pas d'accumulation)
        Apport apportTotal = apportPlats;
        
        System.out.println("\n=== CALCUL ÉVOLUTION ÉTANG " + idEtang + " - " + date + " ===");
        System.out.println("Nombre de poissons actifs: " + actifs.size());
        System.out.println("Apport du jour: " + apportPlats.getProteine() + "g P, " + 
                          apportPlats.getGlucide() + "g G");
        System.out.println("Pas d'accumulation des restes");
        
        // 6. Répartir l'apport entre les poissons actifs
        Apport apportParPoisson = repartitionService.repartirApportParPoisson(apportTotal, actifs.size());
        
        System.out.println("Apport par poisson: " + apportParPoisson.getProteine() + "g P, " + 
                          apportParPoisson.getGlucide() + "g G");
        
        // 7. Calculer les nouveaux restes (prendre le premier poisson comme exemple)
        if (!actifs.isEmpty()) {
            Poisson premierPoisson = actifs.get(0);
            Apport nouveauxRestes = repartitionService.calculerReste(
                apportParPoisson, 
                actifs.size(), 
                premierPoisson.getRace().getBesoinProteine(),
                premierPoisson.getRace().getBesoinGlucide()
            );
            
            System.out.println("Nouveaux restes: " + nouveauxRestes.getProteine() + "g P, " + 
                              nouveauxRestes.getGlucide() + "g G");
            
            // Sauvegarder les nouveaux restes (pour info seulement)
            resteService.updateRestesEtang(idEtang, nouveauxRestes, date);
        }
        
        // 8. Pour chaque poisson actif, calculer et enregistrer l'évolution
        for (Poisson poisson : actifs) {
            // Calculer l'augmentation
            double augmentation = calculerAugmentationPoisson(poisson, apportParPoisson);
            
            // Calculer le poids final
            double poidsFinal = calculerPoidsFinal(poisson, augmentation, date);
            
            // Enregistrer dans la base
            enregistrerEvolution(poisson, date, poidsFinal);
            
            System.out.println(poisson.getNom() + " (" + poisson.getRace().getNom() + "): " +
                              "augmentation = " + String.format("%.2f", augmentation) + "g, " +
                              "poids final = " + String.format("%.2f", poidsFinal) + "g");
        }
        
        System.out.println("=== FIN CALCUL ===\n");
    }
}
