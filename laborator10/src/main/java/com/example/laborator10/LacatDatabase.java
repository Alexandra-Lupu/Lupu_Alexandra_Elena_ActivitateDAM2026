package com.example.laborator10;

import androidx.room.Database;
import androidx.room.RoomDatabase;

// o singura tabela
@Database(entities = {Lacat.class}, version = 1)
public abstract class LacatDatabase extends RoomDatabase {

    // prin aceasta metoda obtinem DAO-ul, ca sa apelam insert, getAll etc.
    public abstract LacatDAO lacatDao();
}