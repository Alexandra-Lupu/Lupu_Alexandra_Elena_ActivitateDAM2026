package com.example.laborator10;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class AdaugareLista extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adaugare_lista);

        // lista cutoate lacatele pt c2
        List<Lacat> lacate = MainActivity.database.lacatDao().getAll();

        // c2- afisez lista
        ListView listView = findViewById(R.id.lacate_LV);
//        ArrayAdapter<Lacat> adapter = new ArrayAdapter<>(this,
//                android.R.layout.simple_list_item_1, lacate);

        // citim setarile (daca nu exista: marime 16, negru)
        SharedPreferences setari = getSharedPreferences("setari", MODE_PRIVATE);
        int dimensiune = setari.getInt("dimensiune", 16);
        int culoare = setari.getInt("culoare", Color.BLACK);

        ArrayAdapter<Lacat> adapter = new ArrayAdapter<Lacat>(this,
                android.R.layout.simple_list_item_1, lacate) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                TextView tv = (TextView) super.getView(position, convertView, parent);
                tv.setTextSize(dimensiune);
                tv.setTextColor(culoare);
                return tv;
            }
        };
        listView.setAdapter(adapter);

        // c3- cautare dupa marca
        EditText cautaEt = findViewById(R.id.cauta_ET);
        Button cautaBtn = findViewById(R.id.cauta_BTN);

        cautaBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String marca = cautaEt.getText().toString();
                //cauta marca
                List<Lacat> gasite = MainActivity.database.lacatDao().getByMarca(marca);

                // afisare in acelasi lv pt lacatele gasite
                ArrayAdapter<Lacat> adapterGasite = new ArrayAdapter<>(AdaugareLista.this,
                        android.R.layout.simple_list_item_1, gasite);
                listView.setAdapter(adapterGasite);
            }
        });

        // c4 -dupa criteriu-  longclick si sterg
        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                // lacatul pe care s-a apasat
                Lacat lacat = (Lacat) parent.getItemAtPosition(position);

//                MainActivity.database.lacatDao().delete(lacat);
//                // reincarc lista
//                List<Lacat> ramase = MainActivity.database.lacatDao().getAll();
//                listView.setAdapter(new ArrayAdapter<>(AdaugareLista.this,
//                        android.R.layout.simple_list_item_1, ramase));
//                Toast.makeText(AdaugareLista.this, "Lacat sters", Toast.LENGTH_SHORT).show();


                // Lab11
                // deschid fisierul de preferinte
                SharedPreferences sp;
                sp = getSharedPreferences("favorite", MODE_PRIVATE);

                // scriem lacatul in fav
                SharedPreferences.Editor editor = sp.edit();
                //mai multe lacate
                editor.putString("fav_" + lacat.getId(), lacat.toString());
                editor.commit();   // oblig

                Toast.makeText(AdaugareLista.this, "Adaugat la favorite", Toast.LENGTH_SHORT).show();
                return true;
            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}