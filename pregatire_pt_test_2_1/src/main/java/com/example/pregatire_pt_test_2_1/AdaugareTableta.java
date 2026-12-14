package com.example.pregatire_pt_test_2_1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AdaugareTableta extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adaugare_tableta);

        Spinner sp=findViewById(R.id.sp_model);
        CheckBox cb=findViewById(R.id.cb_rezapa);
        EditText et=findViewById(R.id.et_culoare);
        Button btn=findViewById(R.id.btn_salvare);
        btn.setOnClickListener(v->{
            String model=sp.getSelectedItem().toString();
            Boolean rezApa=cb.isChecked();
            String culoare=et.getText().toString();
            Tableta obj=new Tableta(model,rezApa,culoare);
            MainActivity.database.tabletaDAO().insert(obj);

            Toast.makeText(this, "Tableta a fost salvata", Toast.LENGTH_SHORT).show();
            finish();

        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}