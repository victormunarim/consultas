package org.example;

import org.example.entidades.Consulta;
import org.example.entidades.Medico;
import org.example.entidades.Paciente;
import org.example.controller.ClinicaService;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final DateTimeFormatter DATA_FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final ClinicaService clinicaService = new ClinicaService();

    public static void main(String[] args) {
        int opcao;

        do {
            mostrarMenu();
            opcao = lerInteiro("Escolha uma opcao: ");

            switch (opcao) {
                case 1 -> cadastrarPaciente();
                case 2 -> cadastrarMedico();
                case 3 -> agendarConsulta();
                case 4 -> emitirAtestado();
                case 5 -> adicionarPrescricao();
                case 6 -> listarConsultas();
                case 0 -> System.out.println("Encerrando o sistema.");
                default -> System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("=== Sistema de Consultas Medicas ===");
        System.out.println("1 - Cadastrar paciente");
        System.out.println("2 - Cadastrar medico");
        System.out.println("3 - Agendar consulta");
        System.out.println("4 - Emitir atestado para consulta");
        System.out.println("5 - Prescrever medicamento em consulta");
        System.out.println("6 - Listar consultas");
        System.out.println("0 - Sair");
    }

    private static void cadastrarPaciente() {
        System.out.println();
        System.out.println("--- Cadastro de Paciente ---");
        String nome = lerTexto("Nome: ");
        String cpf = lerTexto("CPF: ");

        Paciente paciente = clinicaService.cadastrarPaciente(nome, cpf);
        System.out.println("Paciente cadastrado: " + paciente);
    }

    private static void cadastrarMedico() {
        System.out.println();
        System.out.println("--- Cadastro de Medico ---");
        String nome = lerTexto("Nome: ");
        String crm = lerTexto("CRM: ");
        String especialidade = lerTexto("Especialidade: ");

        Medico medico = clinicaService.cadastrarMedico(nome, crm, especialidade);
        System.out.println("Medico cadastrado: " + medico);
    }

    private static void agendarConsulta() {
        if (!clinicaService.podeAgendarConsulta()) {
            System.out.println("Cadastre pelo menos um paciente e um medico antes de agendar.");
            return;
        }

        System.out.println();
        System.out.println("--- Agendamento de Consulta ---");
        int pacienteId = escolherPaciente();
        int medicoId = escolherMedico();
        LocalDate data = lerData("Data da consulta (dd/MM/yyyy): ");
        LocalTime horario = lerHorario("Horario da consulta (HH:mm): ");

        Consulta consulta = clinicaService.agendarConsulta(pacienteId, medicoId, data, horario);
        System.out.println("Consulta agendada: " + consulta.resumo());
    }

    private static void emitirAtestado() {
        Consulta consulta = escolherConsulta();
        if (consulta == null) {
            return;
        }

        if (consulta.temAtestado()) {
            System.out.println("Esta consulta ja possui atestado. O texto sera substituido.");
        }

        String descricao = lerTexto("Descricao do atestado: ");
        int diasAfastamento = lerInteiro("Dias de afastamento: ");
        clinicaService.emitirAtestado(consulta.getId(), descricao, diasAfastamento);

        System.out.println("Atestado registrado.");
    }

    private static void adicionarPrescricao() {
        Consulta consulta = escolherConsulta();
        if (consulta == null) {
            return;
        }

        String medicamento = lerTexto("Medicamento: ");
        String dosagem = lerTexto("Dosagem: ");
        String orientacao = lerTexto("Orientacao de uso: ");
        clinicaService.adicionarPrescricao(consulta.getId(), medicamento, dosagem, orientacao);

        System.out.println("Prescricao registrada.");
    }

    private static void listarConsultas() {
        System.out.println();
        System.out.println("--- Consultas ---");

        if (clinicaService.getConsultas().isEmpty()) {
            System.out.println("Nenhuma consulta cadastrada.");
            return;
        }

        for (Consulta consulta : clinicaService.getConsultas()) {
            System.out.println(consulta.detalhes());
        }
    }

    private static int escolherPaciente() {
        System.out.println("Pacientes cadastrados:");
        for (Paciente paciente : clinicaService.getPacientes()) {
            System.out.println(paciente);
        }

        while (true) {
            int id = lerInteiro("ID do paciente: ");
            if (clinicaService.buscarPacientePorId(id).isPresent()) {
                return id;
            }
            System.out.println("Paciente nao encontrado.");
        }
    }

    private static int escolherMedico() {
        System.out.println("Medicos cadastrados:");
        for (Medico medico : clinicaService.getMedicos()) {
            System.out.println(medico);
        }

        while (true) {
            int id = lerInteiro("ID do medico: ");
            if (clinicaService.buscarMedicoPorId(id).isPresent()) {
                return id;
            }
            System.out.println("Medico nao encontrado.");
        }
    }

    private static Consulta escolherConsulta() {
        if (clinicaService.getConsultas().isEmpty()) {
            System.out.println("Nenhuma consulta cadastrada.");
            return null;
        }

        System.out.println("Consultas cadastradas:");
        for (Consulta consulta : clinicaService.getConsultas()) {
            System.out.println(consulta.resumo());
        }

        while (true) {
            int id = lerInteiro("ID da consulta: ");
            Consulta consulta = clinicaService.buscarConsultaPorId(id).orElse(null);
            if (consulta != null) {
                return consulta;
            }
            System.out.println("Consulta nao encontrada.");
        }
    }

    private static String lerTexto(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = scanner.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("Valor obrigatorio.");
        }
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = scanner.nextLine().trim();
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException erro) {
                System.out.println("Digite um numero inteiro valido.");
            }
        }
    }

    private static LocalDate lerData(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = scanner.nextLine().trim();
            try {
                return LocalDate.parse(texto, DATA_FORMATO);
            } catch (DateTimeParseException erro) {
                System.out.println("Data invalida. Use o formato dd/MM/yyyy.");
            }
        }
    }

    private static LocalTime lerHorario(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = scanner.nextLine().trim();
            try {
                return LocalTime.parse(texto);
            } catch (DateTimeParseException erro) {
                System.out.println("Horario invalido. Use o formato HH:mm.");
            }
        }
    }
}
