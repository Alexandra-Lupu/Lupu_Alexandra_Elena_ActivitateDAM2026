package com.example.pregatire_pt_test2;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface CarteDAO {

    @Insert
    void insert(Carte carte);

    @Query("SELECT * FROM Carte")
    List<Carte> getAll();

    @Delete
    void delete(Carte carte);

    @Query("SELECT * FROM Carte WHERE nrPagini > :pagini")
    List<Carte> getByPagini(int pagini);
}
