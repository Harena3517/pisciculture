package com.pisciculture.service;

import com.pisciculture.dao.EvolutionPoidsDAO;
import com.pisciculture.dao.PoissonDAO;
import com.pisciculture.model.EvolutionPoids;
import com.pisciculture.model.Poisson;
import com.pisciculture.model.SituationPoisson;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PoissonService {
    private PoissonDAO poissonDAO = new PoissonDAO();
    private EvolutionPoidsDAO evolutionPoidsDAO = new EvolutionPoidsDAO();

    /**
     * Récupère tous les poissons d'un étang
     */
    public List<Poisson> getPoissonsEtang(int idEtang) throws SQLException {
        return poissonDAO.findByEtang(idEtang);
    }

    /**
     * Récupère les poissons actifs (qui n'ont pas encore atteint leur poids max)
     */
    public List<Poisson> getPoissonsActifs(List<Poisson> poissons, LocalDate date) throws SQLException {
        List<Poisson> poissonsActifs = new ArrayList<>();
        
        for (Poisson poisson : poissons) {
            double poidsActuel = getPoidsActuelPoisson(poisson.getId(), date);
            
            // Un poisson est actif si son poids actuel est inférieur à son poids max
            if (poidsActuel < poisson.getRace().getPoidMax()) {
                poissonsActifs.add(poisson);
            }
        }
        
        return poissonsActifs;
    }

    /**
     * Récupère le poids actuel d'un poisson à une date donnée
     */
    public double getPoidsActuelPoisson(int idPoisson, LocalDate date) throws SQLException {
        // Chercher la dernière évolution avant ou à cette date
        EvolutionPoids dernierPoids = evolutionPoidsDAO.findDernierPoidsPoisson(idPoisson, date);
        
        if (dernierPoids != null) {
            return dernierPoids.getPoids();
        }
        
        // Si aucune évolution trouvée, retourner le poids initial
        Poisson poisson = poissonDAO.findById(idPoisson);
        return poisson != null ? poisson.getPoidInitial() : 0;
    }

    /**
     * Récupère le dernier poids enregistré d'un poisson
     */
    public double getDernierPoidsPoisson(int idPoisson, LocalDate date) throws SQLException {
        return getPoidsActuelPoisson(idPoisson, date);
    }

    /**
     * Mappe un poisson vers sa situation
     */
    public SituationPoisson mapperSituation(Poisson poisson, double poidsActuel) {
        boolean actif = poidsActuel < poisson.getRace().getPoidMax();
        
        return new SituationPoisson(
            poisson.getId(),
            poisson.getNom(),
            poisson.getRace().getNom(),
            poisson.getPoidInitial(),
            poidsActuel,
            poisson.getRace().getPoidMax(),
            actif
        );
    }

    /**
     * Récupère la situation de tous les poissons d'un étang à une date donnée
     */
    public List<SituationPoisson> getSituationEtang(int idEtang, LocalDate date) throws SQLException {
        List<SituationPoisson> situations = new ArrayList<>();
        List<Poisson> poissons = getPoissonsEtang(idEtang);
        
        for (Poisson poisson : poissons) {
            double poidsActuel = getPoidsActuelPoisson(poisson.getId(), date);
            situations.add(mapperSituation(poisson, poidsActuel));
        }
        
        return situations;
    }
}
