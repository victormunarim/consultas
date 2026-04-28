package org.example.entidades;

public class Paciente {
    private final int id;
    private final String nome;
    private final String cpf;

    public Paciente(int id, String nome, String cpf) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return id + " - " + nome + " | CPF: " + cpf;
    }
}
