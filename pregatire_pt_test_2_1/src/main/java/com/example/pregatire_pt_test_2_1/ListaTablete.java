package com.example.pregatire_pt_test_2_1;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class ListaTablete extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_tablete);

        List<Tableta> lista=MainActivity.database.tabletaDAO().getAll();

        ListView lv=findViewById(R.id.lv_lista_tablete);
        ArrayAdapter<Tableta> adapter=new ArrayAdapter<>(this,android.R.layout.simple_list_item_1,lista);
        lv.setAdapter(adapter);

        lv.setOnItemLongClickListener((parent,view,position,id)->{
            Tableta tab=lista.get(position);
            MainActivity.database.tabletaDAO().delete(tab);
            lista.remove(position);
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