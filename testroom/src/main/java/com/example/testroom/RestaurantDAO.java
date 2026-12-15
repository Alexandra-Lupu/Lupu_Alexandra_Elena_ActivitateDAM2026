package com.example.testroom;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface RestaurantDAO {
    @Insert
    void insert(Restaurant restaurant);

    @Query("SELECT * FROM Restaurant")
    List<Restaurant> getAll();

    @Update
    void update(Restaurant restaurant);

    @Delete
    void delete(Restaurant restaurant);

    @Query("SELECT * FROM Restaurant WHERE livrare=1")
    List<Restaurant> getRLivrare();

    @Query("SELECT * FROM Restaurant WHERE pretMediu>=:pret")
    List<Restaurant> getRPretMediu(int pret);
}
