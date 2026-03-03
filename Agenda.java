package com.fatec.ads;

public class Agenda {
    // Atributos privados
    private String data;
    private String hora;
    private String medico;
    private String paciente;

    // Construtor sem parâmetros
    public Agenda() {
        this.data = "";
        this.hora = "";
        this.medico = "";
        this.paciente = "";
    }

    // Construtor com parâmetros
    public Agenda(String data, String hora, String medico, String paciente) {
        this.data = data;
        this.hora = hora;
        this.medico = medico;
        this.paciente = paciente;
    }

    // Getters e Setters
    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public String getMedico() {
        return medico;
    }

    public void setMedico(String medico) {
        this.medico = medico;
    }

    public String getPaciente() {
        return paciente;
    }

    public void setPaciente(String paciente) {
        this.paciente = paciente;
    }

    // Método mostrar
    public void mostrar() {
        System.out.println("Data: " + data);
        System.out.println("Hora: " + hora);
        System.out.println("Médico: " + medico);
        System.out.println("Paciente: " + paciente);
    }

    // Método consultar (mantido da versão original)
    public void consultar() {
        System.out.println("Consulta marcada para " + paciente + " com o médico " + medico + " em " + data + " às " + hora);
    }
}
