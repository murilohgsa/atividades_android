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
    TextView textView;
    ImageView ImageView;

    int imagem[] = new int[]{R.drawable.gardem, R.drawable.happy, R.drawable.patinho,R.drawable.porquinho};

    int posicao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        buttonAvancar = findViewById(R.id.button4);
        buttonVoltar = findViewById(R.id.button3);
        ImageView = findViewById(R.id.imageView);

        buttonAvancar.setOnClickListener(v -> {
            posicao++;
            if(posicao>=imagem.length){
                posicao=0;
            }
            ImageView.setImageResource(imagem[posicao]);

        });
        buttonVoltar.setOnClickListener(v -> {
            posicao--;
            if(posicao<0){
                posicao = imagem.length - 1;
            }
            ImageView.setImageResource(imagem[posicao]);
        });

    }
}