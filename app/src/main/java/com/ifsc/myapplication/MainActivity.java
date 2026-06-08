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
    Button button;

    EditText edpeso, edalt;
    ImageView ImageView;
    TextView textView;

    int imagem[] = new int[]{R.drawable.abaixopeso, R.drawable.normal, R.drawable.obesidade1, R.drawable.obesidade2,R.drawable.obesidade3, R.drawable.sobrepeso};



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        button = findViewById(R.id.button);
        edpeso = findViewById(R.id.edPeso);
        ImageView = findViewById(R.id.imageView);
        edalt = findViewById(R.id.edAltura);
        textView = findViewById(R.id.textView);

        button.setOnClickListener(v -> {
            String strPeso = edpeso.getText().toString().trim();
            String strAlt = edalt.getText().toString().trim();
            if(strPeso.isEmpty()){
                edalt.setError("Informe o peso");
                edalt.requestFocus();
                return;
            }

            if (strAlt.isEmpty()){
                edpeso.setError("Informe a altura");
                edpeso.requestFocus();
                return;
            }

            Double peso = Double.parseDouble(edpeso.getText().toString());
            Double altura = Double.parseDouble(edalt.getText().toString());
            double imc = peso/(altura*altura);
            textView.setText(String.format("IMC: %.2f", imc));

            if(imc < 18.5){
                ImageView.setImageResource(imagem[0]);
            }else if(imc <= 24.9){
                ImageView.setImageResource(imagem[1]);
            }else if(imc <= 29.9){
                ImageView.setImageResource(imagem[5]);
            } else if (imc <= 34.9){
                ImageView.setImageResource(imagem[3]);
            } else if (imc <= 39.9) {
                ImageView.setImageResource(imagem[4]);
            } else if (imc > 40) {
                ImageView.setImageResource(imagem[2]);
            }else{
                textView.setText("Algo deu errado!");
            }


        });

    }
}