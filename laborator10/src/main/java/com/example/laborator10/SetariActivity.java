package com.example.laborator10;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SetariActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_setari);


        EditText dimensiuneEt = findViewById(R.id.dimensiune_ET);
        RadioGroup culoareRg = findViewById(R.id.culoare_RG);
        Button salveazaBtn = findViewById(R.id.salveazaSetari_BTN);

        salveazaBtn.setOnClickListener(v->{
                int dimensiune = Integer.parseInt(dimensiuneEt.getText().toString());

                // nr de culoare- Color
                int culoare = Color.BLACK;
                if (culoareRg.getCheckedRadioButtonId() == R.id.rosu_RB) {
                    culoare = Color.RED;
                } else if (culoareRg.getCheckedRadioButtonId() == R.id.albastru_RB) {
                    culoare = Color.BLUE;
                }

                // salvare in sharedpreferences
                SharedPreferences sp;
                sp = getSharedPreferences("setari", MODE_PRIVATE);
                SharedPreferences.Editor editor = sp.edit();
                editor.putInt("dimensiune", dimensiune);
                editor.putInt("culoare", culoare);
                editor.commit();

                Toast.makeText(SetariActivity.this, "Setari salvate", Toast.LENGTH_SHORT).show();
                finish();

        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}