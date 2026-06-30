package com.ifsc.myapplication;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.ifsc.myapplication.NotaController;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ImageButton imageButton;

    ListView listView;
    SQLiteDatabase banco;

    NotaController controlador;

    ArrayList<Notas> notas =new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.edTitulo), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        imageButton = findViewById(R.id.imageButton);
        listView = findViewById(R.id.listView3);
        controlador = new NotaController(this);
        listarNotas();



        imageButton.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, MainActivity2.class);
            startActivity(intent);
        });

        listView.setOnItemClickListener((parent, view, position, id) ->{
                Notas nota = notas.get(position);
                Intent intent = new Intent(MainActivity.this,MainActivity2.class);
                intent.putExtra("id", nota.getId());
                startActivity(intent);

        });


    }
    @Override
    protected void onResume(){
        super.onResume();
        listarNotas();
    }
    public void listarNotas(){

        notas = controlador.listarNotas();

        ArrayAdapter<Notas> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,notas);

        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent,view,position,id) -> {
            Notas nota = notas.get(position);
            Intent intent = new Intent(MainActivity.this, MainActivity2.class);
            intent.putExtra("id", nota.getId());
            startActivity(intent);
        });
    }

}
