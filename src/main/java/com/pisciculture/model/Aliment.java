package com.pisciculture.model;

public class Aliment {
    private int id;
    private String nom;
    private double prixAchat;
    private double pourcentApportProteine;
    private double pourcentApportGlucide;

    public Aliment() {}

    public Aliment(int id, String nom, double prixAchat, 
                   double pourcentApportProteine, double pourcentApportGlucide) {
        this.id = id;
        this.nom = nom;
        this.prixAchat = prixAchat;
        this.pourcentApportProteine = pourcentApportProteine;
        this.pourcentApportGlucide = pourcentApportGlucide;
    }

    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public double getPrixAchat() { return prixAchat; }
    public void setPrixAchat(double prixAchat) { this.prixAchat = prixAchat; }

    public double getPourcentApportProteine() { return pourcentApportProteine; }
    public void setPourcentApportProteine(double pourcentApportProteine) { 
        this.pourcentApportProteine = pourcentApportProteine; 
    }

    public double getPourcentApportGlucide() { return pourcentApportGlucide; }
    public void setPourcentApportGlucide(double pourcentApportGlucide) { 
        this.pourcentApportGlucide = pourcentApportGlucide; 
    }

    @Override
    public String toString() {
        return "Aliment{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prixAchat=" + prixAchat +
                ", pourcentApportProteine=" + pourcentApportProteine +
                ", pourcentApportGlucide=" + pourcentApportGlucide +
                '}';
    }
}
