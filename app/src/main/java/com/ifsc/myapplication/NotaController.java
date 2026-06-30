package com.ifsc.myapplication;

import android.content.Context;

import java.util.ArrayList;

public class NotaController {
    private NotasDAO notasDAO;

    public NotaController(Context context) {
        notasDAO = new NotasDAO(context);
    }

    public boolean cadastraNota(String titulo, String conteudo){
        Notas nota= new Notas(titulo,conteudo);

        return notasDAO.insereNotas(nota);
    }

    public void atualizarNota(int id, String titulo, String conteudo){
        Notas nota = new Notas(id, titulo, conteudo);
        notasDAO.updateNotas(nota);
    }

    public boolean excluirNota(int id){
        return notasDAO.deletarNota(id);
    }

    public Notas pegaNota(int id){
        return notasDAO.pegarNota(id);
    }
    public ArrayList<Notas> listarNotas(){
        return notasDAO.listarNotas();
    }
}
