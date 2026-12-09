package com.example.laborator10;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

public class MainActivity extends AppCompatActivity {
    public static LacatDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        //deschide bd si o salveaza in var
        database = Room.databaseBuilder(
                this,
                LacatDatabase.class,
                "LacatDatabase"
        ).allowMainThreadQueries().build();

        Button adaugaBtn = findViewById(R.id.adauga_BTNN);
        adaugaBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddActivity.class);
                startActivity(intent);
            }
        });

        Button listaBtn = findViewById(R.id.lista_BTN);
        listaBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AdaugareLista.class);
                startActivity(intent);
            }
        });

        // Lab11 favorite
        Button favoriteBtn = findViewById(R.id.id_btn_favorite);
        favoriteBtn.setOnClickListener(v-> {
                Intent intent = new Intent(MainActivity.this, FavoriteActivity.class);
                startActivity(intent);
        });

        //  setari
        Button setariBtn = findViewById(R.id.id_btn_setari);
        setariBtn.setOnClickListener(v->{
                Intent intent = new Intent(MainActivity.this, SetariActivity.class);
                startActivity(intent);

        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


    }
}