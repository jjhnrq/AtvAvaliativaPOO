/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author jjhnr
 */
public class EscolaApp {
    public static void main(String[] args) {
        Escola escola = new Escola("Escola Modelo", "Dra. Diretora");

        Professor prof = new Professor("Carlos Silva", "11122233344");
        escola.contratarProfessor(prof);
        prof.setSalario(5000);

        Turma t1 = new Turma("TURMA-A");
        t1.setHorario("08:00-12:00");
        escola.adicionarTurma(t1);

        // alocar professor na turma
        t1.inserirProfessorNaTurma(prof);

        Aluno a1 = new Aluno("João", "99988877766", "MAT2025-001");
        escola.matricularAluno(a1, t1);

        Disciplina dPort = new Disciplina("Português");
        dPort.setHorario("08:00-09:30");
        dPort.adicionarProfessor(prof);
        a1.adicionarDisciplina(dPort);

        // professor insere notas
        prof.inserirNotas(a1, new double[] {7.5, 8.0, 6.0, 9.0});
        prof.definirSituacaoAcademicaDoAluno(a1);

        // colaborador
        Colaborador col = new Colaborador("Mariana", "44433322211");
        escola.contratarColaborador(col);
        escola.definirEscalaDoColaborador(col, "Seg-Sex 07:00-15:00");
        col.verificarEscalaDeTrabalho();

        // mostrar comprovante
        a1.consultarComprovanteMatricula();
    }
}

