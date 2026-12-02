package com.example.laborator10;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;


// scriem doar SEMNATURILE, Room face implementarea
@Dao
public  interface LacatDAO {

    // c1. inserare: adauga un lacat in tabela
    @Insert
    void insert(Lacat lacat);

    // c2. selectie: toate lacatele din tabela
    @Query("SELECT * FROM lacate")
    List<Lacat> getAll();

    // c3. selectez llacatele cu o anumita marca
    @Query("SELECT * FROM lacate WHERE marca = :marca")
    List<Lacat> getByMarca(String marca);

    // c4. sterge un lacat din tabela la click lung
    @Delete
    void delete(Lacat lacat);
}