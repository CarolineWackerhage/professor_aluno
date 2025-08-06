package com.blusoft.escola.entities;

public class ProfessorTurma {
    private int professorId;
    private int turmaId;

    public ProfessorTurma(int professorId, int turmaId) {
        this.professorId = professorId;
        this.turmaId = turmaId;
    }

    public int getProfessorId() {
        return professorId;
    }
    public int getTurmaId() {
        return turmaId;
    }


    public void setProfessorId(int professorId) {
        this.professorId = professorId;
    }
    public void setTurmaId(int turmaId) {
        this.turmaId = turmaId;
    }
}