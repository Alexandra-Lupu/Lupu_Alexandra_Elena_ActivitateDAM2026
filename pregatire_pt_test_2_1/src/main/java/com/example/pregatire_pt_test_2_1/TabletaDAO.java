package com.example.pregatire_pt_test_2_1;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface TabletaDAO {
    @Insert
    void insert(Tableta tableta);

    @Delete
    void delete(Tableta tableta);

    @Query("SELECT * FROM Tableta")
    List<Tableta> getAll();

    @Query("SELECT * FROM Tableta WHERE model='Samsung'")
    List<Tableta> getTableta();
}
