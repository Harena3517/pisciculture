package com.pisciculture.model;

public class Race {
    private int id;
    private String nom;
    private double prixVente;
    private double prixAchat;
    private double poidMax;
    private double capaciteAugmentation;
    private double besoinProteine;
    private double besoinGlucide;

    public Race() {}

    public Race(int id, String nom, double prixVente, double prixAchat, 
                double poidMax, double capaciteAugmentation, 
                double besoinProteine, double besoinGlucide) {
        this.id = id;
        this.nom = nom;
        this.prixVente = prixVente;
        this.prixAchat = prixAchat;
        this.poidMax = poidMax;
        this.capaciteAugmentation = capaciteAugmentation;
        this.besoinProteine = besoinProteine;
        this.besoinGlucide = besoinGlucide;
    }

    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public double getPrixVente() { return prixVente; }
    public void setPrixVente(double prixVente) { this.prixVente = prixVente; }

    public double getPrixAchat() { return prixAchat; }
    public void setPrixAchat(double prixAchat) { this.prixAchat = prixAchat; }

    public double getPoidMax() { return poidMax; }
    public void setPoidMax(double poidMax) { this.poidMax = poidMax; }

    public double getCapaciteAugmentation() { return capaciteAugmentation; }
    public void setCapaciteAugmentation(double capaciteAugmentation) { 
        this.capaciteAugmentation = capaciteAugmentation; 
    }

    public double getBesoinProteine() { return besoinProteine; }
    public void setBesoinProteine(double besoinProteine) { 
        this.besoinProteine = besoinProteine; 
    }

    public double getBesoinGlucide() { return besoinGlucide; }
    public void setBesoinGlucide(double besoinGlucide) { 
        this.besoinGlucide = besoinGlucide; 
    }

    @Override
    public String toString() {
        return "Race{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prixVente=" + prixVente +
                ", prixAchat=" + prixAchat +
                ", poidMax=" + poidMax +
                ", capaciteAugmentation=" + capaciteAugmentation +
                ", besoinProteine=" + besoinProteine +
                ", besoinGlucide=" + besoinGlucide +
                '}';
    }
}
