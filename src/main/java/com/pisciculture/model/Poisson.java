package com.pisciculture.model;

public class Poisson {
    private int id;
    private String nom;
    private int idRace;
    private Race race;
    private double poidInitial;
    private int idEtang;

    public Poisson() {}

    public Poisson(int id, String nom, int idRace, double poidInitial, int idEtang) {
        this.id = id;
        this.nom = nom;
        this.idRace = idRace;
        this.poidInitial = poidInitial;
        this.idEtang = idEtang;
    }

    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public int getIdRace() { return idRace; }
    public void setIdRace(int idRace) { this.idRace = idRace; }

    public Race getRace() { return race; }
    public void setRace(Race race) { this.race = race; }

    public double getPoidInitial() { return poidInitial; }
    public void setPoidInitial(double poidInitial) { this.poidInitial = poidInitial; }

    public int getIdEtang() { return idEtang; }
    public void setIdEtang(int idEtang) { this.idEtang = idEtang; }

    @Override
    public String toString() {
        return "Poisson{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", idRace=" + idRace +
                ", poidInitial=" + poidInitial +
                ", idEtang=" + idEtang +
                '}';
    }
}
