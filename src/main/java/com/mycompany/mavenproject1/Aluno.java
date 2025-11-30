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
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Aluno {
    private String nome;
    private String cpf;
    private int idade;
    private String genero;
    private String responsavel;
    private double[] notas = new double[4];
    private String matricula;
    private List<Disciplina> disciplinas = new ArrayList<>();
    private Turma turma;
    private Map<Disciplina, Integer> frequencias = new HashMap<>();

    public Aluno(String nome, String cpf, String matricula) {
        this.nome = nome;
        this.cpf = cpf;
        this.matricula = matricula;
    }

    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public String getMatricula() { return matricula; }
    public Turma getTurma() { return turma; }
    public void setTurma(Turma turma) { this.turma = turma; }

    public void setNotas(double[] notas) {
        if (notas == null) return;
        int len = Math.min(notas.length, this.notas.length);
        for (int i = 0; i < len; i++) this.notas[i] = notas[i];
    }

    public void verSuasNotas() {
        System.out.printf("Notas de %s: ", nome);
        for (double n : notas) System.out.print(n + " ");
        System.out.println();
    }

    public void registrarFrequencia(Disciplina d, boolean presente) {

    }

    public void consultarFrequencias() {
        System.out.println("Frequências de " + nome + ":");
    }

    public void consultarHistorico() {
        System.out.printf("Histórico de %s (notas):%n", nome);
        verSuasNotas();
    }

    public void consultarComprovanteMatricula() {
        System.out.printf("Comprovante de matrícula: %s - Aluno: %s - Turma: %s%n",
                matricula, nome, turma != null ? turma.getIdentificador() : "Sem turma");
    }

    public void consultarGradeDeHorario() {
        if (disciplinas.isEmpty()) {
            System.out.println("Nenhuma disciplina cadastrada.");
            return;
        }
        System.out.println("Grade de horário de " + nome + ":");
        disciplinas.forEach(Disciplina::exibirGradeDeHorario);
    }

    public void adicionarDisciplina(Disciplina d) {
        if (!disciplinas.contains(d)) {
            disciplinas.add(d);
            d.adicionarAluno(this);
        }
    }

    // fiz esse pela net rsrs
    
    public double calcularMedia() {
        double soma = 0;
        for (double n : notas) soma += n;
        return notas.length > 0 ? soma / notas.length : 0.0;
    }

    public void exibirFrequencias() {
        consultarFrequencias();
    }
}

