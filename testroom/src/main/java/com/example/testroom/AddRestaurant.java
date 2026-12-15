package com.example.testroom;

import android.media.Rating;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AddRestaurant extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_restaurant);

        EditText et1=findViewById(R.id.et_nume);
        EditText et2=findViewById(R.id.et_pretMediu);
        Spinner sp=findViewById(R.id.sp_tipBucatarie);
        RadioGroup rg=findViewById(R.id.rg_nrLocuri);
        RatingBar ratingBar=findViewById(R.id.rb_nota);
        Switch sw=findViewById(R.id.sw_livrare);
        CheckBox ch=findViewById(R.id.cb_parcare);
        Button btn=findViewById(R.id.btn_salveaza);
        btn.setOnClickListener(v->{
            String nume=et1.getText().toString();
            float pret=Float.parseFloat(et2.getText().toString());
            String tipBuc=sp.getSelectedItem().toString();
            RadioButton rb=findViewById(rg.getCheckedRadioButtonId());
            int nrlocuri=Integer.parseInt(rb.getText().toString());
            int nota=(int)ratingBar.getRating();
            Boolean livrari=sw.isChecked();
            Boolean parcare=ch.isChecked();

            Restaurant obj=new Restaurant(nume,pret,tipBuc,nrlocuri,nota,livrari,parcare);
            MainActivity.database.restaurantDAO().insert(obj);
            Toast.makeText(this, R.string.restaurantul_a_fost_adaugat,Toast.LENGTH_SHORT).show();
            finish();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}