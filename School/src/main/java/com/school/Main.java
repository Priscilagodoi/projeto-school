/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.school;

/**
 *
 * @author Priscila Godoi
 */public class Main {
    public static void main(String[] args) {

        // Criando objetos
        Aluno a1 = new Aluno("1", "Ana Silva", "ana@gmail.com");
        Aluno a2 = new Aluno("2", "Bianca Gomes", "biancagomesgmail");

        Professor professor = new Professor("P1", "Carlos Almeida", "Historia");
        Disciplina disciplina = new Disciplina("HIS01", "Historia");

        Turma turma = new Turma("T1", "3 Ano A", disciplina, professor);

        // Chamadas de métodos (sem lógica na main)
        turma.adicionarAluno(a1);
        turma.adicionarAluno(a2);

        turma.validarNumeroMinimo();
        a1.validarEmail();
        a2.validarEmail();

        turma.listarAlunos();

        // Exibir turma
        System.out.println(turma);
    }
}