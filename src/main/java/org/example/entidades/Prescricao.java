package org.example.entidades;

public class Prescricao {
    private final String medicamento;
    private final String dosagem;
    private final String orientacao;

    public Prescricao(String medicamento, String dosagem, String orientacao) {
        this.medicamento = medicamento;
        this.dosagem = dosagem;
        this.orientacao = orientacao;
    }

    @Override
    public String toString() {
        return medicamento + " | Dosagem: " + dosagem + " | Orientacao: " + orientacao;
    }
}
