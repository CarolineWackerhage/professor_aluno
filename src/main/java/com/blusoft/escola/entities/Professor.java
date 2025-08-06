package com.blusoft.escola.entities;

public class Professor {
    private int id;
    private String nome;


    public Professor(int id, String nome, String email) {
        this.id = id;
        this.nome = nome;

    }

    public int getId() {
        return id;
    }
    public String getNome() {
        return nome;
    }


    public void setId(int id) {
        this.id = id;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
}