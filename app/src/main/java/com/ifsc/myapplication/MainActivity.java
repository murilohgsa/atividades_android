package com.ifsc.myapplication;

import android.database.Cursor;import android.database.sqlite.SQLiteDatabase;import android.os.Bundle;import android.widget.ArrayAdapter;import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;import java.util.ArrayList;import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    SQLiteDatabase banco;

    ArrayList<String> nomes;
    ArrayAdapter<String> adapter;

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

        listView = findViewById(R.id.listView);
        nomes = new ArrayList<>(Arrays.asList("Murilo", "Gabriel", "Hudson", "Natasha", "Romulo", "Andrei", "Kayki", "Luiz", "Guilherme"));

        banco = this.openOrCreateDatabase("banco", getBaseContext().MODE_PRIVATE, null);
        banco.execSQL("CREATE TABLE IF NOT EXISTS alunos (_id INTEGER PRIMARY KEY AUTOINCREMENT, nome TEXT)");

        Cursor cursor = banco.rawQuery("SELECT nome FROM alunos", null);
        cursor.moveToFirst();

        if(cursor.moveToFirst()){
            do{
                String s = cursor.getString(cursor.getColumnIndexOrThrow("nome"));
                nomes.add(s);
            }while (cursor.moveToNext());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, nomes);
        listView.setAdapter(adapter);

    }


}