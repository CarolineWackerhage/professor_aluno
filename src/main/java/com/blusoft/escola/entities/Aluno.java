package com.blusoft.escola.entities;

public class Aluno {
        private int id;
        private String nome;
        private int turmaId;

        public Aluno(int id, String nome, int turmaId) {
            this.id = id;
            this.nome = nome;
            this.turmaId = turmaId;
        }

    public int getId() {
            return id;
    }
    public String getNome() {
            return nome;
    }
    public int getTurmaId() {
         return turmaId;
    }



    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTurmaId(int turmaId) {
        this.turmaId = turmaId;
    }
}
