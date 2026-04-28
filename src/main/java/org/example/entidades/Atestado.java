package org.example.entidades;

public class Atestado {
    private final String descricao;
    private final int diasAfastamento;

    public Atestado(String descricao, int diasAfastamento) {
        this.descricao = descricao;
        this.diasAfastamento = diasAfastamento;
    }

    @Override
    public String toString() {
        return descricao + " | Dias de afastamento: " + diasAfastamento;
    }
}
