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

public class Professor {
    private String nome;
    private String cpf;
    private int idade;
    private String genero;
    private double salario;
    private List<Disciplina> disciplinas = new ArrayList<>();
    private List<Turma> turmas = new ArrayList<>();
    private List<Aluno> alunos = new ArrayList<>();
    private boolean suspenso = false;

    public Professor(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    // getters / setters
    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public void setSalario(double salario) { this.salario = salario; }
    public double getSalario() { return salario; }
    public List<Turma> getTurmas() { return turmas; }
    public boolean isSuspenso() { return suspenso; }
    public void setSuspenso(boolean suspenso) { this.suspenso = suspenso; }

    // Disciplinas
    public void adicionarDisciplina(Disciplina d) {
        if (!disciplinas.contains(d)) {
            disciplinas.add(d);
            d.adicionarProfessor(this);
        }
    }

    public void verificarDisciplinas() {
        System.out.println("Disciplinas de " + nome + ":");
        disciplinas.forEach(d -> System.out.println(" - " + d.getNome()));
    }

    // Notas e presença: métodos básicos que alteram dados do aluno
    public void inserirNotas(Aluno aluno, double[] notas) {
        aluno.setNotas(notas);
    }

    public void colocarPresenca(Aluno aluno, Disciplina d, boolean presente) {
        aluno.registrarFrequencia(d, presente);
    }

    public void verificarCronogramaDasDisciplinas() {
        disciplinas.forEach(Disciplina::exibirGradeDeHorario);
    }

    public void verificarPresenca(Aluno aluno) {
        aluno.exibirFrequencias();
    }

    public void definirSituacaoAcademicaDoAluno(Aluno aluno) {
        double media = aluno.calcularMedia();
        String situacao = media >= 6.0 ? "Aprovado" : "Reprovado";
        System.out.printf("Aluno %s - média %.2f - Situação: %s%n", aluno.getNome(), media, situacao);
    }
}
