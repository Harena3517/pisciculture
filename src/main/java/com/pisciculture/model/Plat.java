package com.pisciculture.model;

public class Plat {
    private int id;
    private int idAliment;
    private Aliment aliment;
    private double poids;

    public Plat() {}

    public Plat(int id, int idAliment, double poids) {
        this.id = id;
        this.idAliment = idAliment;
        this.poids = poids;
    }

    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdAliment() { return idAliment; }
    public void setIdAliment(int idAliment) { this.idAliment = idAliment; }

    public Aliment getAliment() { return aliment; }
    public void setAliment(Aliment aliment) { this.aliment = aliment; }

    public double getPoids() { return poids; }
    public void setPoids(double poids) { this.poids = poids; }

    @Override
    public String toString() {
        return "Plat{" +
                "id=" + id +
                ", idAliment=" + idAliment +
                ", poids=" + poids +
                '}';
    }
}
