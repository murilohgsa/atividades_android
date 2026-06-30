package com.ifsc.myapplication;

public class Notas {
    private int id;
    private String titulo;
    private String conteudo;

    public Notas(int id, String titulo, String conteudo) {
        this.titulo = titulo;
        this.conteudo = conteudo;
        this.id = id;
    }
    public Notas(String titulo, String conteudo){
        this.titulo = titulo;
        this.conteudo = conteudo;
    }

    public int getId(){
        return id;
    }
    public String getTitulo(){
        return titulo;
    }

    public String getConteudo(){
        return conteudo;
    }

    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public void setConteudo(String conteudo){
        this.conteudo = conteudo;
    }

    @Override
    public String toString(){
        return titulo;
    }
}
