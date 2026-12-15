package com.example.testroom;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "Restaurant")
public class Restaurant {
    @PrimaryKey(autoGenerate = true)
    private int idRestaurant;
    private String nume;
    private float pretMediu;
    private String tipBucatarie;
    private int nrLocuri;
    private int nota;
    private boolean livrare;
    private boolean parcare;

    public Restaurant() {
    }

    @Ignore
    public Restaurant(String nume, float pretMediu, String tipBucatarie, int nrLocuri, int nota, boolean livrare, boolean parcare) {
        this.nume = nume;
        this.pretMediu = pretMediu;
        this.tipBucatarie = tipBucatarie;
        this.nrLocuri = nrLocuri;
        this.nota = nota;
        this.livrare = livrare;
        this.parcare = parcare;
    }

    public int getIdRestaurant() {
        return idRestaurant;
    }

    public String getNume() {
        return nume;
    }

    public float getPretMediu() {
        return pretMediu;
    }

    public String getTipBucatarie() {
        return tipBucatarie;
    }

    public int getNrLocuri() {
        return nrLocuri;
    }

    public int getNota() {
        return nota;
    }

    public boolean isLivrare() {
        return livrare;
    }

    public boolean isParcare() {
        return parcare;
    }

    public void setIdRestaurant(int idRestaurant) {
        this.idRestaurant = idRestaurant;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public void setPretMediu(float pretMediu) {
        this.pretMediu = pretMediu;
    }

    public void setTipBucatarie(String tipBucatarie) {
        this.tipBucatarie = tipBucatarie;
    }

    public void setNrLocuri(int nrLocuri) {
        this.nrLocuri = nrLocuri;
    }

    public void setNota(int nota) {
        this.nota = nota;
    }

    public void setLivrare(boolean livrare) {
        this.livrare = livrare;
    }

    public void setParcare(boolean parcare) {
        this.parcare = parcare;
    }

    @Override
    public String toString() {
        return "Restaurant{" +
                "idRestaurant=" + idRestaurant +
                ", nume='" + nume + '\'' +
                ", pretMediu=" + pretMediu +
                ", tipBucatarie='" + tipBucatarie + '\'' +
                ", nrLocuri=" + nrLocuri +
                ", nota=" + nota +
                ", livrare=" + livrare +
                ", parcare=" + parcare +
                '}';
    }
}