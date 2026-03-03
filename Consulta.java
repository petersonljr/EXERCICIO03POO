package com.fatec.ads;

public class Consulta {
    // Atributos privados
    private String hora;
    private String data;
    private Medico medico;
    private Paciente paciente;
    private String motivo;
    private String historico;

    // Construtor sem parâmetros
    public Consulta() {
        this.hora = "";
        this.data = "";
        this.medico = null;
        this.paciente = null;
        this.motivo = "";
        this.historico = "";
    }

    // Construtor com parâmetros
    public Consulta(String hora, String data, Medico medico, Paciente paciente, String motivo, String historico) {
        this.hora = hora;
        this.data = data;
        this.medico = medico;
        this.paciente = paciente;
        this.motivo = motivo;
        this.historico = historico;
    }

    // Getters e Setters
    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getHistorico() {
        return historico;
    }

    public void setHistorico(String historico) {
        this.historico = historico;
    }

    // Método mostrar
    public void mostrar() {
        System.out.println("Data: " + data);
        System.out.println("Hora: " + hora);
        System.out.println("Médico: " + (medico != null ? medico.toString() : "Não definido"));
        System.out.println("Paciente: " + (paciente != null ? paciente.toString() : "Não definido"));
        System.out.println("Motivo: " + motivo);
        System.out.println("Histórico: " + historico);
    }

    // Métodos da classe
    public void marcar() {
        System.out.println("Consulta marcada para " + paciente + " com " + medico + " em " + data + " às " + hora);
    }

    public void cancelar() {
        System.out.println("Consulta cancelada.");
    }

    public void consultar() {
        System.out.println("Consulta em andamento...");
    }

    public void realizar() {
        System.out.println("Consulta realizada.");
    }

    public void atualizar() {
        System.out.println("Consulta atualizada.");
    }
}
