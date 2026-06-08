package com.ifsc.myapplication;

import android.content.Intent;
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
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v,insets) ->{
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left,systemBars.top,systemBars.right,systemBars.bottom);
            return insets;
        });

        button = findViewById(R.id.button);
        edpeso = findViewById(R.id.edPeso);
        ImageView = findViewById(R.id.imageView);
        edalt = findViewById(R.id.edAltura);
        textView = findViewById(R.id.textView);

        button.setOnClickListener(v -> {
            String strPeso1 = edpeso.getText().toString();
            String strAltura = edalt.getText().toString();

            if (strPeso1.isEmpty()){
                edpeso.setError("Informe um peso");
                edpeso.requestFocus();
                return;
            }

            if(strAltura.isEmpty()){
                edalt.setError("Informe uma altura");
                edalt.requestFocus();
                return;
            }

            Double peso = Double.parseDouble(strPeso1);
            Double altura = Double.parseDouble(strAltura);
            double imc = peso/(altura*altura);
            textView.setText(String.format("IMC: %.2f", imc));

            int imagemSelecionada = imagem[0];
            if(imc < 18.5){
                imagemSelecionada = imagem[0];
            }else if(imc <= 24.9){
                imagemSelecionada = imagem[1];
            }else if(imc <= 29.9){
                imagemSelecionada = imagem[5];
            } else if (imc <= 34.9){
                imagemSelecionada = imagem[3];
            } else if (imc <= 39.9) {
                imagemSelecionada = imagem[4];
            } else if (imc > 40) {
                imagemSelecionada = imagem[2];
            }else{
                textView.setText("Algo deu errado!");
            }

            Intent i = new Intent(getApplicationContext(), MainActivity2.class);
            i.putExtra("pesoUsr", peso);
            i.putExtra("alturaUsr", altura);
            i.putExtra("imagemUsr", imagemSelecionada);
            startActivity(i);

        });


    }
}