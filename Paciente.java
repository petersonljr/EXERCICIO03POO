package com.fatec.ads;

public class Paciente {
    // Atributos privados
    private int codigo;
    private String nome;
    private String email;

    // Construtor sem parâmetros
    public Paciente() {
        this.codigo = 0;
        this.nome = "";
        this.email = "";
    }

    // Construtor com parâmetros
    public Paciente(int codigo, String nome, String email) {
        this.codigo = codigo;
        this.nome = nome;
        this.email = email;
    }

    // Getters e Setters
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Método mostrar
    public void mostrar() {
        System.out.println(">>>>> Paciente <<<<<");
        System.out.println("Código: " + codigo);
        System.out.println("Nome: " + nome);
        System.out.println("Email: " + email);
    }

    // Sobrescrevendo toString para facilitar exibição em outras classes
    @Override
    public String toString() {
        return "Paciente [Código=" + codigo + ", Nome=" + nome + ", Email=" + email + "]";
    }
}
