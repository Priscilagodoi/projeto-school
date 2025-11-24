/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.school;

/**
 *
 * @author Priscila Godoi
 */

public class Colaborador {

    private String id;
    private String nome;
    private String cargo;

    public Colaborador(String id, String nome, String cargo) {
        this.id = id;
        this.nome = nome;
        this.cargo = cargo;
    }

    // Método simples de validação do cargo (lógica obrigatória da atividade)
    public boolean validarCargo() {
        if (cargo == null || cargo.length() < 3) {
            System.out.println("Cargo inválido para colaborador: " + nome);
            return false;
        }
        return true;
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public String getCargo() {
        return cargo;
    }

    @Override
    public String toString() {
        return nome + " - " + cargo;
    }
}