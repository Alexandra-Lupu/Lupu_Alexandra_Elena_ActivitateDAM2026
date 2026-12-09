package com.example.pregatire_pt_test2;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "Carte")
public class Carte {
    @PrimaryKey(autoGenerate = true)
    private int idCarte;
    private String titlu;
    private int nrPagini;
    private String gen;
    private boolean disponibila;

    //folosit de Room
    public Carte()
    {

    }

    //folosit de mine
    @Ignore
    public Carte( String titlu, int nrPagini, String gen, boolean disponibila) {
        //this.idCarte = idCarte;
        this.titlu = titlu;
        this.nrPagini = nrPagini;
        this.gen = gen;
        this.disponibila = disponibila;
    }

    public int getIdCarte() {
        return idCarte;
    }

    public String getTitlu() {
        return titlu;
    }

    public int getNrPagini() {
        return nrPagini;
    }

    public String getGen() {
        return gen;
    }

    public boolean isDisponibila() {
        return disponibila;
    }

    public void setIdCarte(int idCarte) {
        this.idCarte = idCarte;
    }

    public void setTitlu(String titlu) {
        this.titlu = titlu;
    }

    public void setNrPagini(int nrPagini) {
        this.nrPagini = nrPagini;
    }

    public void setGen(String gen) {
        this.gen = gen;
    }

    public void setDisponibila(boolean disponibila) {
        this.disponibila = disponibila;
    }

    @Override
    public String toString() {
        return "Carte{" +
                "idCarte=" + idCarte +
                ", titlu='" + titlu + '\'' +
                ", nrPagini=" + nrPagini +
                ", gen='" + gen + '\'' +
                ", disponibila=" + disponibila +
                '}';
    }
}
