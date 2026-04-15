package com.ifsc.myapplication;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    int i = 0;
    TextView tv;

    EditText editTextMin, editTextMax;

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

        Log.v("ciclovida", "onCreate");

        Button b = findViewById(R.id.button);
        tv = findViewById(R.id.textView2);
        editTextMax = findViewById(R.id.edMax);
        editTextMin = findViewById(R.id.edMin);

        b.setOnClickListener(v -> {
            String strEdmin = editTextMin.getText().toString();
            String strEdmax = editTextMax.getText().toString();

            if (strEdmin.isEmpty()){
                editTextMin.setError("Informe o valor min");
                return;
            }

            if (strEdmax.isEmpty()){
                editTextMax.setError("Informe o valor max");
                return;
            }

            int min, max;
            min = Integer.parseInt(strEdmin);
            max = Integer.parseInt(strEdmax);

            Random random = new Random();

            tv.setText(Integer.toString(random.nextInt(max-min)+1));
        });
    }

    @Override
    protected void onPause() {
        super.onPause();
        Toast.makeText(this, "Olá",Toast.LENGTH_SHORT).show();
        Log.v("ciclovida", "onPause");

    }


}