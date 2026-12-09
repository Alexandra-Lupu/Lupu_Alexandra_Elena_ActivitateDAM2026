package com.example.pregatire_pt_test2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    public static CarteDatabase database;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        database = Room.databaseBuilder(this, CarteDatabase.class, "CarteDatabase")
                .allowMainThreadQueries()
                .build();

        Button btn=findViewById(R.id.id_btn_adauga_carte);
        btn.setOnClickListener(v->{
            Intent intent=new Intent(this, AdaugaCarte.class);
            startActivity(intent);
        });

        Button btn2=findViewById(R.id.id_btn_afiseaza_lista);
        btn2.setOnClickListener(v->{
            Intent inte=new Intent(this, ListaCarti.class);
            startActivity(inte);
        });

        Button btnCautare = findViewById(R.id.id_btn_cautare);
        btnCautare.setOnClickListener(v -> {
            EditText etPagini = findViewById(R.id.id_et_carti_cautate);
            int pagini = Integer.parseInt(etPagini.getText().toString());

            List<Carte> gasite = database.carteDAO().getByPagini(pagini);

            Toast.makeText(this, gasite.toString(), Toast.LENGTH_LONG).show();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}