/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject1;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author jjhnr
 */

public class Escola {
    private String nome;
    private String diretor;
    private List<Professor> professores = new ArrayList<>();
    private List<Turma> turmas = new ArrayList<>();
    private List<Aluno> alunos = new ArrayList<>();
    private List<Colaborador> colaboradores = new ArrayList<>();

    public Escola(String nome, String diretor) {
        this.nome = nome;
        this.diretor = diretor;
    }

    // get e set
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getDiretor() { return diretor; }
    public void setDiretor(String diretor) { this.diretor = diretor; }

    public boolean matricularAluno(Aluno aluno, Turma turma) {
        if (alunos.contains(aluno)) return false;
        alunos.add(aluno);
        if (turma != null) {
            boolean ok = turma.inserirAlunoNaTurma(aluno);
            if (ok) aluno.setTurma(turma);
        }
        return true;
    }

    public boolean expulsarAluno(Aluno aluno) {
        Turma t = aluno.getTurma();
        if (t != null) t.removerAlunoDaTurma(aluno);
        alunos.remove(aluno);
        return true;
    }

    public void orientarAluno(Aluno aluno, String orientacao) {
        // Exemplo simples: registra orientação nos logs (ou poderia ser armazenada)
        System.out.printf("Orientação ao aluno", aluno.getNome(), orientacao);
    }

    // Professores
    public boolean contratarProfessor(Professor p) {
        if (professores.contains(p)) return false;
        professores.add(p);
        return true;
    }

    public boolean demitirProfessor(Professor p) {
        for (Turma t : new ArrayList<>(p.getTurmas())) {
            t.removerProfessorDaTurma(p);
        }
        professores.remove(p);
        return true;
    }

    public boolean suspenderProfessor(Professor p) {
        if (!professores.contains(p)) return false;
        p.setSuspenso(true);
        return true;
    }

    // Colaboradores
    public boolean contratarColaborador(Colaborador c) {
        if (colaboradores.contains(c)) return false;
        colaboradores.add(c);
        return true;
    }

    public boolean demitirColaborador(Colaborador c) {
        if (!colaboradores.contains(c)) return false;
        colaboradores.remove(c);
        return true;
    }

    public boolean suspenderColaborador(Colaborador c) {
        if (!colaboradores.contains(c)) return false;
        c.setSuspenso(true);
        return true;
    }

    public void definirEscalaDoColaborador(Colaborador c, String escala) {
        if (colaboradores.contains(c)) {
            c.setEscala(escala);
        }
    }

    public void adicionarTurma(Turma t) {
        if (!turmas.contains(t)) turmas.add(t);
    }

}
