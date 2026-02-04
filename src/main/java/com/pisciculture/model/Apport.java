package com.pisciculture.model;

public class Apport {
    private double proteine;
    private double glucide;

    public Apport() {
        this.proteine = 0;
        this.glucide = 0;
    }

    public Apport(double proteine, double glucide) {
        this.proteine = proteine;
        this.glucide = glucide;
    }

    // Getters et Setters
    public double getProteine() { return proteine; }
    public void setProteine(double proteine) { this.proteine = proteine; }

    public double getGlucide() { return glucide; }
    public void setGlucide(double glucide) { this.glucide = glucide; }

    public void ajouterProteine(double quantite) {
        this.proteine += quantite;
    }

    public void ajouterGlucide(double quantite) {
        this.glucide += quantite;
    }

    @Override
    public String toString() {
        return "Apport{" +
                "proteine=" + proteine +
                ", glucide=" + glucide +
                '}';
    }
}
