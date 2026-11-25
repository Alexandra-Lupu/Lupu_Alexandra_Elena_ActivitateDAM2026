package com.example.lab9;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class Vreme extends AppCompatActivity {

    //cheia, o sterg inainte de push
    private static final String API_KEY = " ";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_vreme);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        EditText orasEt = findViewById(R.id.id_et_scrie_oras);
        Button cautaBtn = findViewById(R.id.id_btn_cauta_oras);
        TextView rezultatTv = findViewById(R.id.tv_afiseaza_oras);

        //firele: executor = fir secundar (internet), handler = intoarcerea pe firul principal (ecran)
        Executor executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.myLooper());


        cautaBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // orasul dat
                String oras = orasEt.getText().toString();

                // firu secundar, pe net
                executor.execute(new Runnable() {
                    @Override
                    public void run() {
                        // linku metodei city search + orasul scris
                        String link = "https://dataservice.accuweather.com/locations/v1/cities/search?apikey=" + API_KEY + "&q=" + oras;

                        try {
                            // deschid conex la link
                            URL url = new URL(link);
                            //HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                            conn.setRequestProperty("Authorization", "Bearer " + API_KEY);   // cheia noua se trimite in header

                            // raspunsu
                            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                            StringBuilder builder = new StringBuilder("");
                            String linie;
                            while ((linie = reader.readLine()) != null) {
                                builder.append(linie);
                            }

                            // parsarea
                            JSONArray vector = new JSONArray(builder.toString());
                            JSONObject obiect = vector.getJSONObject(0);
                            String cheieOras = obiect.getString("Key");

                            // inapoi la firul principal
                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    Toast.makeText(Vreme.this, "Cheie oras: " + cheieOras, Toast.LENGTH_LONG).show();
                                    rezultatTv.setText("Cheie oras: " + cheieOras);
                                }
                            });

                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            }
        });
    }
}
