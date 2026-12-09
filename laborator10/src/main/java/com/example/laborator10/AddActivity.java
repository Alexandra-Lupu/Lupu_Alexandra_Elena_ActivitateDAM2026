package com.example.laborator10;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class AddActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add);


        EditText marcaEt = findViewById(R.id.marca_ET);
        EditText culoareEt = findViewById(R.id.culoare_ET);
        EditText tipEt = findViewById(R.id.tip_ET);
        EditText pretEt = findViewById(R.id.pret_ET);
        Button salveazaBtn = findViewById(R.id.salveaza_BTN);

        salveazaBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                //raspunsu utiliz
                String marca = marcaEt.getText().toString();
                String culoare = culoareEt.getText().toString();
                String tip = tipEt.getText().toString();
                int pret = Integer.parseInt(pretEt.getText().toString());

                Lacat lacat = new Lacat(marca, culoare, tip, pret);

                // C1- il salvez in bd
                MainActivity.database.lacatDao().insert(lacat);



                // Lab11
                // salvam lacatul si in fisier
                try {
                    FileOutputStream fos;
                    fos = openFileOutput("lacate", MODE_APPEND);
                    fos.write((lacat.toString() + "\n").getBytes());
                    fos.close();
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                } catch (IOException e) {
                    e.printStackTrace();
                }



                Toast.makeText(AddActivity.this, "Lacat salvat in baza de date", Toast.LENGTH_SHORT).show();
                finish();   //ma intorc in main
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}