/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author jjhnr
 */
public class Colaborador {
    private String nome;
    private String cpf;
    private int idade;
    private String genero;
    private String cargo;
    private double salario;
    private boolean suspenso = false;
    private String escala;

    public Colaborador(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    // getters / setters
    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }
    public boolean isSuspenso() { return suspenso; }
    public void setSuspenso(boolean suspenso) { this.suspenso = suspenso; }
    public String getEscala() { return escala; }
    public void setEscala(String escala) { this.escala = escala; }

    public void verificarEscalaDeTrabalho() {
        System.out.printf("Escala de", nome, escala);
    }

    public void baterPonto() {
        System.out.printf("Bateu ponto", nome);
    }
}

