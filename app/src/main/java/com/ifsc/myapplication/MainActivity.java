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

import java.text.DecimalFormat;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    Button buttonImc;
    ImageView imageview;
    EditText edtPeso, edtAltura;
    int imagens[] = new int[]{R.drawable.abaixopeso,
            R.drawable.normal,
            R.drawable.obesidade1,
            R.drawable.obesidade2,
            R.drawable.obesidade3,
            R.drawable.sobrepeso,
            R.drawable.perfil
    };

    TextView txtImc;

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


        buttonImc = findViewById(R.id.btnImc);
        imageview = findViewById(R.id.imageView);
        edtPeso = findViewById(R.id.edtPeso);
        edtAltura = findViewById(R.id.edtAltura);
        txtImc = findViewById(R.id.txtImc);

        imageview.setImageResource(imagens[6]);

        buttonImc.setOnClickListener(v -> {
            double imc = 0;

            DecimalFormat dc = new DecimalFormat();

            double altura = Double.parseDouble(edtAltura.getText().toString());
            double peso = Double.parseDouble(edtPeso.getText().toString());

            imc = peso / (altura*altura);

            txtImc.setText(dc.format(imc));

            if(imc < 19){imageview.setImageResource(R.drawable.abaixopeso); return;};
            if(imc < 25){imageview.setImageResource(R.drawable.normal); return;};
            if(imc < 30){imageview.setImageResource(R.drawable.sobrepeso); return;};
            if(imc < 34){imageview.setImageResource(R.drawable.obesidade1); return;};
            if(imc < 40){imageview.setImageResource(R.drawable.obesidade2); return;};
            if(imc > 40){imageview.setImageResource(R.drawable.obesidade3); return;};



        });

    }

}