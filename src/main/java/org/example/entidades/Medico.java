package org.example.entidades;

public class Medico {
    private final int id;
    private final String nome;
    private final String crm;
    private final String especialidade;

    public Medico(int id, String nome, String crm, String especialidade) {
        this.id = id;
        this.nome = nome;
        this.crm = crm;
        this.especialidade = especialidade;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return id + " - " + nome + " | CRM: " + crm + " | " + especialidade;
    }
}
