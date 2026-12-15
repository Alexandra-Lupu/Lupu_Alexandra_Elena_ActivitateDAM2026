package com.example.testroom;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class ListaRestaurante extends AppCompatActivity {
    private List<Restaurant> lista=MainActivity.database.restaurantDAO().getAll();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_restaurante);

        ListView lv=findViewById(R.id.lv_lista_restaurante);
        ArrayAdapter<Restaurant> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, lista);
        lv.setAdapter(adapter);

        lv.setOnItemClickListener((parent,view,position,id)->{
            Restaurant obj=lista.get(position);
            obj.setPretMediu(obj.getPretMediu()-obj.getPretMediu()*10/100); //modificare in lista
            adapter.notifyDataSetChanged();
            MainActivity.database.restaurantDAO().update(obj);
        });

        lv.setOnItemLongClickListener((parent,view,position,id)->{
            Restaurant obj=lista.get(position);
            lista.remove(position);
            MainActivity.database.restaurantDAO().delete(obj);
            adapter.notifyDataSetChanged();
            return true;
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}