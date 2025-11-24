/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.school;

/**
 *
 * @author Priscila Godoi
 */
public class Professor {
    public String id; 
    public String nome;
    public String disciplina;
    
    public Professor (String id, String nome, String disciplina){
        this.id = id;
        this.nome = nome;
        this.disciplina = disciplina;
    }
    
    public boolean validarDisciplina() {
        return disciplina != null && disciplina.length() >= 3;
    }
    
     @Override
    public String toString() {
        return nome + " - " + disciplina;
    
    }
    
}
