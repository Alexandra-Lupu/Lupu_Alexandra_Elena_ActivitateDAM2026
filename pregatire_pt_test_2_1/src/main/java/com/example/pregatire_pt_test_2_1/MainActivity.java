package com.example.pregatire_pt_test_2_1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

public class MainActivity extends AppCompatActivity {
    public static TabletaDatabase database;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        database = Room.databaseBuilder(this, TabletaDatabase.class, "TabletaDatabase")
                .allowMainThreadQueries()
                .build();
        Button btn=findViewById(R.id.btn_adauga_tab);
        btn.setOnClickListener(v->{
            Intent intent=new Intent(this, AdaugareTableta.class);
            startActivity(intent);
        });

        Button btn2=findViewById(R.id.btn_afiseaza_lista);
        btn2.setOnClickListener(v->{
            Intent inte=new Intent(this, ListaTablete.class);
            startActivity(inte);
        });


        Button btn3=findViewById(R.id.btn_afis_tab_samsung);
        btn3.setOnClickListener(v->{
            Toast.makeText(this,database.tabletaDAO().getTableta().toString(),Toast.LENGTH_LONG).show();
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}