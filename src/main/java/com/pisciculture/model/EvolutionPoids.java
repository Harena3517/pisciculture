package com.pisciculture.model;

import java.time.LocalDate;

public class EvolutionPoids {
    private int id;
    private int idPoisson;
    private LocalDate dateCalcule;
    private double poids;
    private Poisson poisson; // Ajout pour la relation

    public EvolutionPoids() {}

    public EvolutionPoids(int id, int idPoisson, LocalDate dateCalcule, double poids) {
        this.id = id;
        this.idPoisson = idPoisson;
        this.dateCalcule = dateCalcule;
        this.poids = poids;
    }

    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdPoisson() { return idPoisson; }
    public void setIdPoisson(int idPoisson) { this.idPoisson = idPoisson; }

    public LocalDate getDateCalcule() { return dateCalcule; }
    public void setDateCalcule(LocalDate dateCalcule) { this.dateCalcule = dateCalcule; }
    
    // Alias pour la compatibilité avec la JSP
    public LocalDate getDateEvolution() { return dateCalcule; }

    public double getPoids() { return poids; }
    public void setPoids(double poids) { this.poids = poids; }

    public Poisson getPoisson() { return poisson; }
    public void setPoisson(Poisson poisson) { this.poisson = poisson; }

    @Override
    public String toString() {
        return "EvolutionPoids{" +
                "id=" + id +
                ", idPoisson=" + idPoisson +
                ", dateCalcule=" + dateCalcule +
                ", poids=" + poids +
                '}';
    }
}
