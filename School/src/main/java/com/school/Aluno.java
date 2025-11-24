/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.school;

/**
 *
 * @author Priscila
 */
public class Aluno {
    private String id;
    private String nome;
    private String email;

    public Aluno(String id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    // Valida se o email contém @ e um domínio simples
    public boolean validarEmail() {
        if (email == null || !email.contains("@") || !email.contains(".")) {
            System.out.println("E-mail invalido: " + email);
            return false;
        }
        return true;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return nome + " (" + email + ")";
    }
}