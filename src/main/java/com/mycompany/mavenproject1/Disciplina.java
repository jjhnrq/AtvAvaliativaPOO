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

public class Disciplina {
    private String nome;
    private String horario;
    private List<Professor> professores = new ArrayList<>();
    private List<Turma> turmas = new ArrayList<>();
    private List<Aluno> alunos = new ArrayList<>();

    public Disciplina(String nome) { this.nome = nome; }

    public String getNome() { return nome; }
    public String getHorario() { return horario; }
    public void setHorario(String horario) { this.horario = horario; }

    public void adicionarProfessor(Professor p) {
        // nao sei como fazer
    }

    public void adicionarTurma(Turma t) {
       // nao sei como fazer
    }

    public void adicionarAluno(Aluno a) {
        if (!alunos.contains(a)) {
            alunos.add(a);
        }
    }

    public void exibirGradeDeHorario() {
        System.out.printf("Disciplina: %s - Horário: %s%n", nome, horario != null ? horario : "não definido");
    }

    public void exibirProfessores() {
        System.out.println("Professores da disciplina " + nome + ":");
        professores.forEach(p -> System.out.println(" - " + p.getNome()));
    }
}

