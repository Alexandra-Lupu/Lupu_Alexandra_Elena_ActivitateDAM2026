package com.example.pregatire_pt_test2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AdaugaCarte extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adauga_carte);

        Button btnSalvare = findViewById(R.id.id_btn_salvare);
        btnSalvare.setOnClickListener(v-> {
                EditText etDenumire = findViewById(R.id.id_et_denumire_carte);
                Spinner spPagini = findViewById(R.id.id_sp_pagini);
                CheckBox cbDisponibila = findViewById(R.id.id_cb_disponibilitate);
                RadioGroup rgGen = findViewById(R.id.id_rg_gen);

                String titlu = etDenumire.getText().toString();
                int nrPagini = Integer.parseInt(spPagini.getSelectedItem().toString());
                boolean disponibila = cbDisponibila.isChecked();

                RadioButton rbSelectat = findViewById(rgGen.getCheckedRadioButtonId());
                String gen = rbSelectat.getText().toString();

                Carte carte = new Carte(titlu, nrPagini, gen, disponibila);

                MainActivity.database.carteDAO().insert(carte);

                Toast.makeText(this, R.string.cartea_a_fost_salvata, Toast.LENGTH_SHORT).show();
                finish();

        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}