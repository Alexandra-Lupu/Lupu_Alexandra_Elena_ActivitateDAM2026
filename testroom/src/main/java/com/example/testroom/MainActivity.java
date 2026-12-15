package com.example.testroom;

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

public class MainActivity extends AppCompatActivity {

    public static RestaurantDatabase database;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        database= Room.databaseBuilder(this,RestaurantDatabase.class,"RestaurantDatabase").allowMainThreadQueries().build();

        Button btn1=findViewById(R.id.btn_adauga_res);
        btn1.setOnClickListener(v->{
            Intent intent=new Intent(this, AddRestaurant.class);
            startActivity(intent);
        });

        Button btn2=findViewById(R.id.btn_lista_res);
        btn2.setOnClickListener(v->{
            Intent inte=new Intent(this, ListaRestaurante.class);
            startActivity(inte);
        });

        Button btn3=findViewById(R.id.btn_restau_livrare);
        btn3.setOnClickListener(v->{
            Toast.makeText(this,database.restaurantDAO().getRLivrare().toString(),Toast.LENGTH_LONG).show();
        });

        EditText et=findViewById(R.id.et_val_medie_introdusa);
        Button btn4=findViewById(R.id.btn_rest_peste_valoare_medie);
        btn4.setOnClickListener(v->{
            int pret=Integer.parseInt(et.getText().toString());
            Toast.makeText(this,database.restaurantDAO().getRPretMediu(pret).toString(),Toast.LENGTH_LONG).show();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}