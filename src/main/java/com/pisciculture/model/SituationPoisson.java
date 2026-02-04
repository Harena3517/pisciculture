package com.pisciculture.model;

public class SituationPoisson {
    private int idPoisson;
    private String nomPoisson;
    private String nomRace;
    private double poidsInitial;
    private double poidsActuel;
    private double poidMax;
    private boolean actif;

    public SituationPoisson() {}

    public SituationPoisson(int idPoisson, String nomPoisson, String nomRace, 
                           double poidsInitial, double poidsActuel, double poidMax,
                           boolean actif) {
        this.idPoisson = idPoisson;
        this.nomPoisson = nomPoisson;
        this.nomRace = nomRace;
        this.poidsInitial = poidsInitial;
        this.poidsActuel = poidsActuel;
        this.poidMax = poidMax;
        this.actif = actif;
    }

    // Getters et Setters
    public int getIdPoisson() { return idPoisson; }
    public void setIdPoisson(int idPoisson) { this.idPoisson = idPoisson; }

    public String getNomPoisson() { return nomPoisson; }
    public void setNomPoisson(String nomPoisson) { this.nomPoisson = nomPoisson; }

    public String getNomRace() { return nomRace; }
    public void setNomRace(String nomRace) { this.nomRace = nomRace; }

    public double getPoidsInitial() { return poidsInitial; }
    public void setPoidsInitial(double poidsInitial) { this.poidsInitial = poidsInitial; }

    public double getPoidsActuel() { return poidsActuel; }
    public void setPoidsActuel(double poidsActuel) { this.poidsActuel = poidsActuel; }

    public double getPoidMax() { return poidMax; }
    public void setPoidMax(double poidMax) { this.poidMax = poidMax; }

    public boolean isActif() { return actif; }
    public void setActif(boolean actif) { this.actif = actif; }

    public double getAugmentationTotale() {
        return poidsActuel - poidsInitial;
    }

    public double getPourcentageProgression() {
        if (poidMax == 0) return 0;
        return (poidsActuel / poidMax) * 100;
    }

    @Override
    public String toString() {
        return String.format(
            "%-10s | %-10s | Poids Initial: %8.2fg | Poids Actuel: %8.2fg | " +
            "Augmentation: %8.2fg | Max: %8.2fg | Progression: %5.2f%% | Statut: %s",
            nomPoisson, nomRace, poidsInitial, poidsActuel, 
            getAugmentationTotale(), poidMax, getPourcentageProgression(),
            actif ? "ACTIF" : "MAX ATTEINT"
        );
    }
}
