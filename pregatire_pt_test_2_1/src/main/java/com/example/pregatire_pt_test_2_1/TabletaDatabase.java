package com.example.pregatire_pt_test_2_1;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities={Tableta.class},version=1)
public abstract class TabletaDatabase extends RoomDatabase {
    public abstract TabletaDAO tabletaDAO();
}
