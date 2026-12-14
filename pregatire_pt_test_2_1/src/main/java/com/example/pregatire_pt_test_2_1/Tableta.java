package com.example.pregatire_pt_test_2_1;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

//idTableta (cheie primară generată automat), model, spatiuMemorie
// și un atribut la alegere. Clasa este entitate Room.
@Entity(tableName="Tableta")
public class Tableta  {
    @PrimaryKey(autoGenerate = true)
    int idTableta;
    String model;
    boolean rezistentApa;
    String culoare;

    public Tableta() {
    }

    @Ignore
    public Tableta(String model, boolean rezistentApa, String culoare) {
        this.model = model;
        this.rezistentApa=rezistentApa;
        this.culoare = culoare;
    }

    public int getIdTableta() {
        return idTableta;
    }

    public String getModel() {
        return model;
    }

    public boolean rezistentApa() {
        return rezistentApa;
    }

    public String getCuloare() {
        return culoare;
    }

    public void setIdTableta(int idTableta) {
        this.idTableta = idTableta;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setRezistentApa(boolean rezistentApa) {
        this.rezistentApa= rezistentApa;
    }

    public void setCuloare(String culoare) {
        this.culoare = culoare;
    }

    @Override
    public String toString() {
        return "Tableta{" +
                "idTableta=" + idTableta +
                ", model='" + model + '\'' +
                ", rezistentApa=" + rezistentApa +
                ", culoare='" + culoare + '\'' +
                '}';
    }
}
