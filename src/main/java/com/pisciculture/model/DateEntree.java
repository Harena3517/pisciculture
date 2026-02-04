package com.pisciculture.model;

import java.time.LocalDate;

public class DateEntree {
    private int id;
    private int idPoisson;
    private LocalDate dateEntree;

    public DateEntree() {}

    public DateEntree(int id, int idPoisson, LocalDate dateEntree) {
        this.id = id;
        this.idPoisson = idPoisson;
        this.dateEntree = dateEntree;
    }

    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdPoisson() { return idPoisson; }
    public void setIdPoisson(int idPoisson) { this.idPoisson = idPoisson; }

    public LocalDate getDateEntree() { return dateEntree; }
    public void setDateEntree(LocalDate dateEntree) { this.dateEntree = dateEntree; }

    @Override
    public String toString() {
        return "DateEntree{" +
                "id=" + id +
                ", idPoisson=" + idPoisson +
                ", dateEntree=" + dateEntree +
                '}';
    }
}
