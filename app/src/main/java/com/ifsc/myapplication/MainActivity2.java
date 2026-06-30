package com.ifsc.myapplication;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.ifsc.myapplication.NotasDAO;

public class MainActivity2 extends AppCompatActivity {


    EditText etTitulo;
    EditText etConteudo;
    Button button;
    Button button2;
    Button button3;

    NotaController controlador;
    int notaId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.edTitulo), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        etTitulo = findViewById(R.id.etTitulo);
        etConteudo = findViewById(R.id.edConteudo);
        button = findViewById(R.id.button);
        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);
        controlador = new NotaController(this);

        notaId = getIntent().getIntExtra("id", -1);
        if(notaId == -1){
            button3.setVisibility(View.GONE);
        }else{
            Notas notas = controlador.pegaNota(notaId);
            etTitulo.setText(notas.getTitulo());
            etConteudo.setText(notas.getConteudo());
        }
        //botao enviar
        button.setOnClickListener(v->{
            if(notaId == -1){
                controlador.cadastraNota(etTitulo.getText().toString(),etConteudo.getText().toString());

                Toast.makeText(MainActivity2.this, "Nota Enviada", Toast.LENGTH_SHORT).show();
            }else{
                controlador.atualizarNota(notaId,etTitulo.getText().toString(),etConteudo.getText().toString());
            }
            finish();
        });
        //botao para cancelar
        button2.setOnClickListener(v -> {
            finish();
        });
        //botao excluir
        button3.setOnClickListener(v->{
            controlador.excluirNota(notaId);
            Toast.makeText(MainActivity2.this, "Nota Deletada", Toast.LENGTH_SHORT).show();
            finish();
        });

    }

}