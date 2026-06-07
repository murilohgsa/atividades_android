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
    Button button;
    TextView textView;

    EditText edTextMin, edTextMax;

    int i = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        button = findViewById(R.id.button2);
        textView = findViewById(R.id.textView);
        edTextMin = findViewById(R.id.edTextMin);
        edTextMax = findViewById(R.id.edTextMax);

        button.setOnClickListener(v -> {
            i++;
            textView.setText(Integer.toString(i));
            String strEdMin = edTextMin.getText().toString();
            String strEdMax = edTextMax.getText().toString();

            if(strEdMin.isEmpty()){
                edTextMin.setError("Informe o valor máximo");
                edTextMin.requestFocus();
                return;
            };
            if(strEdMax.isEmpty()){
                edTextMax.setError("Informe o valor máximo");
                edTextMax.requestFocus();
                return;
            }
            int min, max;

            min = Integer.parseInt(strEdMin);
            max = Integer.parseInt(strEdMax);

            Random random = new Random();

            textView.setText(Integer.toString(random.nextInt(max-min+1)));
        });

    }
}