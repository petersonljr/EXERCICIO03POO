package com.fatec.ads;

public class Receita {
    // Atributos privados
    private String consulta;
    private String data;
    private String descritivo;

    // Construtor sem parâmetros
    public Receita() {
        this.consulta = "";
        this.data = "";
        this.descritivo = "";
    }

    // Construtor com parâmetros
    public Receita(String consulta, String data, String descritivo) {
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
    public void preescrever() {
        System.out.println("Receita prescrita: " + descritivo + " na data " + data);
    }

    public void consultar() {
        System.out.println("Consultando receita: " + descritivo);
    }

    // Sobrescrevendo toString para facilitar exibição
    @Override
    public String toString() {
        return "Receita [Consulta=" + consulta + ", Data=" + data + ", Descritivo=" + descritivo + "]";
    }
}
