package com.example.laborator10;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;


@Entity(tableName = "lacate")
public class Lacat {

    // cheia primara, generata automat
    @PrimaryKey(autoGenerate = true)
    private int id;

    // numele coloanei din tabela, fara imi ia numele atributului
    @ColumnInfo(name = "marca")
    private String marca;
    private String culoare;
    private String tip;
    private int pret;

    public Lacat()
    {

    }

    // @Ignore = Room nu il foloseste, foloseste constructorul gol + setterii
    @Ignore
    public Lacat(String marca, String culoare, String tip, int pret) {
        this.marca = marca;
        this.culoare = culoare;
        this.tip = tip;
        this.pret = pret;
    }

    //pt ca room sa ajunga la atribute
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getCuloare() { return culoare; }
    public void setCuloare(String culoare) { this.culoare = culoare; }

    public String getTip() { return tip; }
    public void setTip(String tip) { this.tip = tip; }

    public int getPret() { return pret; }
    public void setPret(int pret) { this.pret = pret; }


    @Override
    public String toString() {
        return id + ". " + marca + ", " + culoare + ", " + tip + ", " + pret + " lei";
    }

}