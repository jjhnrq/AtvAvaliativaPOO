/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author jjhnr
 */
import java.util.ArrayList;
import java.util.List;

public class Turma {
    private String identificador;
    private List<Aluno> alunos = new ArrayList<>();
    private String horario;
    private String local;
    private List<Professor> professores = new ArrayList<>();
    private int limiteAlunos = 30;

    public Turma(String identificador) {
        this.identificador = identificador;
    }

    // getters / setters
    public String getIdentificador() { return identificador; }
    public String getHorario() { return horario; }
    public void setHorario(String horario) { this.horario = horario; }
    public String getLocal() { return local; }
    public void setLocal(String local) { this.local = local; }
    public List<Professor> getProfessores() { return professores; }

    public void definirLimiteDeAlunos(int limite) { this.limiteAlunos = limite; }

    public boolean inserirProfessorNaTurma(Professor p) {
        if (professores.contains(p)) return false;
        professores.add(p);
        if (!p.getTurmas().contains(this)) p.getTurmas().add(this);
        return true;
    }

    public boolean removerProfessorDaTurma(Professor p) {
        if (!professores.contains(p)) return false;
        professores.remove(p);
        p.getTurmas().remove(this);
        return true;
    }

    public boolean inserirAlunoNaTurma(Aluno a) {
        if (alunos.size() >= limiteAlunos) return false;
        if (alunos.contains(a)) return false;
        alunos.add(a);
        a.setTurma(this);
        return true;
    }

    public boolean removerAlunoDaTurma(Aluno a) {
        if (!alunos.contains(a)) return false;
        alunos.remove(a);
        a.setTurma(null);
        return true;
    }

    public List<Aluno> getAlunos() { return alunos; }
}
