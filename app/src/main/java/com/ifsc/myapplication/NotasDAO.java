package com.ifsc.myapplication;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;

public class NotasDAO {
    private SQLiteDatabase banco;
    public NotasDAO(Context context){
        banco = context.openOrCreateDatabase("banco", Context.MODE_PRIVATE,null);
        banco.execSQL("CREATE TABLE IF NOT EXISTS notas(_id INTEGER PRIMARY KEY AUTOINCREMENT, titulo TEXT, conteudo TEXT)");
    }

    public boolean insereNotas(Notas nota){
        ContentValues contentValues = new ContentValues();
        contentValues.put("titulo", nota.getTitulo());
        contentValues.put("conteudo",nota.getConteudo());
        return banco.insert("notas", null, contentValues) > 0;
    }

    public boolean deletarNota(int id){
        return banco.delete("notas", "_id=?", new String[]{String.valueOf(id)}) > 0;
    }

    public void updateNotas(Notas nota){
        ContentValues contentValues = new ContentValues();

        contentValues.put("titulo", nota.getTitulo());
        contentValues.put("conteudo", nota.getConteudo());
        banco.update("notas", contentValues, "_id=?", new String[]{String.valueOf(nota.getId())});
    }

    public Notas pegarNota(int id){
        Cursor cursor = banco.rawQuery("SELECT * FROM notas WHERE _id=?", new String[]{String.valueOf(id)});
        Notas nota = null;

        if(cursor.moveToFirst()){
            nota = new Notas(
                    cursor.getInt(cursor.getColumnIndexOrThrow("_id")),
                    cursor.getString(cursor.getColumnIndexOrThrow("titulo")),
                    cursor.getString(cursor.getColumnIndexOrThrow("conteudo")));
        }
        cursor.close();
        return nota;
    }
    public ArrayList<Notas> listarNotas() {
        ArrayList<Notas> notas = new ArrayList<>();
        notas.clear();
        Cursor cursor = banco.rawQuery("SELECT _id, titulo, conteudo FROM notas", null);
        if (cursor.moveToFirst()) {


            do {
                notas.add(new Notas(cursor.getInt(cursor.getColumnIndexOrThrow("_id")),
                        cursor.getString(cursor.getColumnIndexOrThrow("titulo")),
                        cursor.getString(cursor.getColumnIndexOrThrow("conteudo"))));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return notas;
    }




}
