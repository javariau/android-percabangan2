package com.example.checkbox;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

    }
    public void cb(View view){
        CheckBox bola = findViewById(R.id.cbsepak);
        CheckBox renang =findViewById(R.id.cbrenang);
        CheckBox baca = findViewById(R.id.cbbaca);
        CheckBox ngoding = findViewById(R.id.cbngoding);

//        untuk mengambil nilai kita bikin variable dulu
        String hobi ="";
        if (bola.isChecked()){
            hobi=hobi+"\n sepak bola ";
        }
        if (renang.isChecked()){
            hobi=hobi+"\n renang ";
        }
        if (baca.isChecked()){
            hobi=hobi+"\n membaca ";
        }
        if (ngoding.isChecked()){
            hobi=hobi+"\n ngoding ";
        }
        Toast.makeText(this,"hobi terpilih"+hobi,Toast.LENGTH_LONG).show();
    }
}