/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.school;
import java.util.ArrayList;

/**
 *
 * @author Priscila Godoi
 */
public class Turma {
    private String id;
    private String nome;
    private Disciplina disciplina;
    private Professor professor;
    private ArrayList<Aluno> alunos = new ArrayList<>();

    public Turma(String id, String nome, Disciplina disciplina, Professor professor) {
        this.id = id;
        this.nome = nome;
        this.disciplina = disciplina;
        this.professor = professor;
    }

    public void adicionarAluno(Aluno aluno) {
        if (aluno != null) {
            alunos.add(aluno);
        }
    }

    public boolean validarNumeroMinimo() {
        if (alunos.size() < 1) {
            System.out.println("A turma precisa de pelo menos 1 aluno.");
            return false;
        }
        return true;
    }

    public void listarAlunos() {
        System.out.println("\nAlunos da turma:");
        for (Aluno a : alunos) {
            System.out.println("- " + a);
        }
    }

    @Override
    public String toString() {
        return "Turma: " + nome + "\nDisciplina: " + disciplina + "\nProfessor: " + professor;
    }
}