package com.fatec.ads;

public class Exame {
    // Atributos privados
    private String consulta;
    private String data;
    private String descritivo;

    // Construtor sem parâmetros
    public Exame() {
        this.consulta = "";
        this.data = "";
        this.descritivo = "";
    }

    // Construtor com parâmetros
    public Exame(String consulta, String data, String descritivo) {
        this.consulta = consulta;
        this.data = data;
        this.descritivo = descritivo;
    }

    // Getters e Setters
    public String getConsulta() {
        return consulta;
    }

    public void setConsulta(String consulta) {
        this.consulta = consulta;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getDescritivo() {
        return descritivo;
    }

    public void setDescritivo(String descritivo) {
        this.descritivo = descritivo;
    }

    // Método mostrar
    public void mostrar() {
        System.out.println("Consulta: " + consulta);
        System.out.println("Data: " + data);
        System.out.println("Descritivo: " + descritivo);
    }

    // Métodos originais
    public void solicitar() {
        System.out.println("Exame solicitado: " + descritivo + " na data " + data);
    }

    public void consultar() {
        System.out.println("Consultando exame: " + descritivo);
    }
}
