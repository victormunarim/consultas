package org.example.entidades;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Consulta {
    private static final DateTimeFormatter DATA_FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final int id;
    private final Paciente paciente;
    private final Medico medico;
    private final LocalDate data;
    private final LocalTime horario;
    private Atestado atestado;
    private final List<Prescricao> prescricoes = new ArrayList<>();

    public Consulta(int id, Paciente paciente, Medico medico, LocalDate data, LocalTime horario) {
        this.id = id;
        this.paciente = paciente;
        this.medico = medico;
        this.data = data;
        this.horario = horario;
    }

    public int getId() {
        return id;
    }

    public boolean temAtestado() {
        return atestado != null;
    }

    public void emitirAtestado(String descricao, int diasAfastamento) {
        this.atestado = new Atestado(descricao, diasAfastamento);
    }

    public void adicionarPrescricao(String medicamento, String dosagem, String orientacao) {
        prescricoes.add(new Prescricao(medicamento, dosagem, orientacao));
    }

    public String resumo() {
        return id + " - " + data.format(DATA_FORMATO) + " " + horario
                + " | Paciente: " + paciente.getNome()
                + " | Medico: " + medico.getNome();
    }

    public String detalhes() {
        StringBuilder texto = new StringBuilder();
        texto.append(resumo()).append(System.lineSeparator());

        if (atestado == null) {
            texto.append("  Atestado: nao emitido").append(System.lineSeparator());
        } else {
            texto.append("  Atestado: ").append(atestado).append(System.lineSeparator());
        }

        if (prescricoes.isEmpty()) {
            texto.append("  Prescricoes: nenhuma");
        } else {
            texto.append("  Prescricoes:").append(System.lineSeparator());
            for (Prescricao prescricao : prescricoes) {
                texto.append("    - ").append(prescricao).append(System.lineSeparator());
            }
        }

        return texto.toString();
    }
}
