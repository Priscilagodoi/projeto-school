/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.school;

/**
 *
 * @author Priscila Godoi
 */
public class Disciplina {
    private String codigo;
    private String nome;

    public Disciplina(String codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
    }

    public boolean validarNome() {
        return nome != null && nome.length() > 2;
    }

    @Override
    public String toString() {
        return codigo + " - " + nome;
    }
}