package org.example.controller;

import org.example.entidades.Consulta;
import org.example.entidades.Medico;
import org.example.entidades.Paciente;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class ClinicaService {
    private final List<Paciente> pacientes = new ArrayList<>();
    private final List<Medico> medicos = new ArrayList<>();
    private final List<Consulta> consultas = new ArrayList<>();

    private int proximoPacienteId = 1;
    private int proximoMedicoId = 1;
    private int proximoConsultaId = 1;

    public Paciente cadastrarPaciente(String nome, String cpf) {
        Paciente paciente = new Paciente(proximoPacienteId++, nome, cpf);
        pacientes.add(paciente);
        return paciente;
    }

    public Medico cadastrarMedico(String nome, String crm, String especialidade) {
        Medico medico = new Medico(proximoMedicoId++, nome, crm, especialidade);
        medicos.add(medico);
        return medico;
    }

    public Consulta agendarConsulta(int pacienteId, int medicoId, LocalDate data, LocalTime horario) {
        Paciente paciente = buscarPacientePorId(pacienteId)
                .orElseThrow(() -> new IllegalArgumentException("Paciente nao encontrado."));
        Medico medico = buscarMedicoPorId(medicoId)
                .orElseThrow(() -> new IllegalArgumentException("Medico nao encontrado."));

        Consulta consulta = new Consulta(proximoConsultaId++, paciente, medico, data, horario);
        consultas.add(consulta);
        return consulta;
    }

    public void emitirAtestado(int consultaId, String descricao, int diasAfastamento) {
        Consulta consulta = buscarConsultaObrigatoria(consultaId);
        consulta.emitirAtestado(descricao, diasAfastamento);
    }

    public void adicionarPrescricao(int consultaId, String medicamento, String dosagem, String orientacao) {
        Consulta consulta = buscarConsultaObrigatoria(consultaId);
        consulta.adicionarPrescricao(medicamento, dosagem, orientacao);
    }

    public boolean podeAgendarConsulta() {
        return !pacientes.isEmpty() && !medicos.isEmpty();
    }

    public Optional<Paciente> buscarPacientePorId(int id) {
        return pacientes.stream()
                .filter(paciente -> paciente.getId() == id)
                .findFirst();
    }

    public Optional<Medico> buscarMedicoPorId(int id) {
        return medicos.stream()
                .filter(medico -> medico.getId() == id)
                .findFirst();
    }

    public Optional<Consulta> buscarConsultaPorId(int id) {
        return consultas.stream()
                .filter(consulta -> consulta.getId() == id)
                .findFirst();
    }

    public List<Paciente> getPacientes() {
        return Collections.unmodifiableList(pacientes);
    }

    public List<Medico> getMedicos() {
        return Collections.unmodifiableList(medicos);
    }

    public List<Consulta> getConsultas() {
        return Collections.unmodifiableList(consultas);
    }

    private Consulta buscarConsultaObrigatoria(int id) {
        return buscarConsultaPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Consulta nao encontrada."));
    }
}
