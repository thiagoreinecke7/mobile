package com.ifsc.myapplication;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    Button buttonAvancar, buttonVoltar;
    ImageView imageview;
    int imagens[] = new int[]{R.drawable.cachorro,
            R.drawable.gardem,
            R.drawable.happy,
            R.drawable.patinho,
            R.drawable.porquinho};
    int i = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        buttonVoltar = findViewById(R.id.btnVoltar);
        buttonAvancar = findViewById(R.id.btnAvancar);
        imageview = findViewById(R.id.imageView);

        buttonAvancar.setOnClickListener(v -> {
            i++;
            if(i >= imagens.length){
                i = 0;
            }
            imageview.setImageResource(imagens[i]);
        });

        buttonVoltar.setOnClickListener(v -> {
            i--;
            if(i <0){
                i = imagens.length-1;
            }
            imageview.setImageResource(imagens[i]);
        });

    }

    @Override
    protected void onResume() {
        super.onResume();
        imageview.setImageResource(imagens[i]);
    }
}