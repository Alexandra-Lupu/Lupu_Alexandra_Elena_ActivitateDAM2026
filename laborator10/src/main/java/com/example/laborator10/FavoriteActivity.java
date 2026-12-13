package com.example.laborator10;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class FavoriteActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_favorite);


        // fisier fav
        SharedPreferences sp;
        sp = getSharedPreferences("favorite", MODE_PRIVATE);

        // perechile cheie-valoare, mai multe obiecte
        Map<String, ?> toate = sp.getAll();

        // valorile, textul, in lista
        List<String> favorite = new ArrayList<>();
        for (Object valoare : toate.values()) {
            favorite.add(valoare.toString());
        }

        // afisare in listview
        ListView listView = findViewById(R.id.id_lv_favorite);
//        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
//                android.R.layout.simple_list_item_1, favorite);

        // citim setarile (daca nu exista: marime 16, negru)
        SharedPreferences setari = getSharedPreferences("setari", MODE_PRIVATE);
        int dimensiune = setari.getInt("dimensiune", 16);
        int culoare = setari.getInt("culoare", Color.BLACK);

        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this,
                android.R.layout.simple_list_item_1, favorite) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                TextView tv = (TextView) super.getView(position, convertView, parent);
                tv.setTextSize(dimensiune);
                tv.setTextColor(culoare);
                return tv;
            }
        };
        listView.setAdapter(adapter);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}