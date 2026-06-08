package com.ifsc.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity2 extends AppCompatActivity {
    TextView textView;
    ImageView imageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        Button b = findViewById(R.id.button3);
        textView = findViewById(R.id.textView4);
        imageView = findViewById(R.id.imageView2);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v,insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        b.setOnClickListener(v -> {
            finish();
        });

        Intent i = getIntent();
        Bundle bundle = i.getExtras();

        Double peso = bundle.getDouble("pesoUsr");
        Double altura = bundle.getDouble("alturaUsr");
        double imc = peso / (altura*altura);

        int imagem = bundle.getInt("imagemUsr");
        imageView.setImageResource(imagem);

        textView.setText(String.format("IMC: %.2f", imc));
    }
}