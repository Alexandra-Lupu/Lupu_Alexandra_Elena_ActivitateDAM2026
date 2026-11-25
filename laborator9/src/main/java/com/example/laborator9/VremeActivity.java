package com.example.laborator9;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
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

public class VremeActivity extends AppCompatActivity {

    // cheia, trb stearsa inainte de push
    // private static final String API_KEY = "";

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

        EditText etOras = findViewById(R.id.et_oras);
        Spinner spZile = findViewById(R.id.sp_zile);
        Button btnCauta = findViewById(R.id.btn_cauta);
        TextView tvRezultat = findViewById(R.id.tv_rezultat);

        // executor = apelul pe firul secundar
        // handler = intoarcerea pe firul principal
        Executor executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        btnCauta.setOnClickListener(v -> {
            String oras = etOras.getText().toString();

            String metoda;
            if (spZile.getSelectedItemPosition() == 0) {
                metoda = "1day";
            } else {
                metoda = "5day";
            }

            executor.execute(() -> {
                try {
                    //cheia orasului
                    String linkOras = "https://dataservice.accuweather.com/locations/v1/cities/search?apikey="
                            + API_KEY + "&q=" + oras;
                    String jsonOras = getJson(linkOras);

                    // raspunsul este un vector de obiecte -> luam primul obiect si din el "Key"
                    JSONArray vectorOrase = new JSONArray(jsonOras);
                    JSONObject primulOras = vectorOrase.getJSONObject(0);
                    String cheieOras = primulOras.getString("Key");
                    Log.d("Laborator9", "Cheie oras: " + cheieOras);

                    handler.post(() -> Toast.makeText(VremeActivity.this,
                            "Cheie oras: " + cheieOras, Toast.LENGTH_SHORT).show());


                    // metric=true ca sa primim temperaturile in grade Celsius
                    String linkVreme = "https://dataservice.accuweather.com/forecasts/v1/daily/" + metoda + "/"
                            + cheieOras + "?apikey=" + API_KEY + "&metric=true";
                    String jsonVreme = getJson(linkVreme);

                    // parsare
                    JSONObject obiectVreme = new JSONObject(jsonVreme);
                    JSONArray zile = obiectVreme.getJSONArray("DailyForecasts");

                    StringBuilder rezultat = new StringBuilder();
                    for (int i = 0; i < zile.length(); i++) {
                        JSONObject zi = zile.getJSONObject(i);
                        String data = zi.getString("Date").substring(0, 10);

                        JSONObject temperatura = zi.getJSONObject("Temperature");
                        double min = temperatura.getJSONObject("Minimum").getDouble("Value");
                        double max = temperatura.getJSONObject("Maximum").getDouble("Value");

                        rezultat.append(data)
                                .append(": min ").append(min).append("°C")
                                .append(", max ").append(max).append("°C\n");
                    }

                    // ne intoarcem pe firul principal
                    handler.post(() -> tvRezultat.setText(rezultat.toString()));

                } catch (Exception e) {
                    e.printStackTrace();
                    handler.post(() -> tvRezultat.setText("Eroare: " + e.getMessage()));
                }
            });
        });
    }


    private String getJson(String link) throws Exception {
        URL url = new URL(link);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestProperty("Authorization", "Bearer " + API_KEY);

        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder builder = new StringBuilder();
        String linie;
        while ((linie = reader.readLine()) != null) {
            builder.append(linie);
        }
        reader.close();
        conn.disconnect();
        return builder.toString();
    }
}
