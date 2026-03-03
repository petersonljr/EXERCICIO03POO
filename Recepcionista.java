package com.fatec.ads;

public class Recepcionista {
    // Atributos privados
    private String nome;
    private String cpf;
    private String telefone;
    private String senha;

    // Construtor sem parâmetros
    public Recepcionista() {
        this.nome = "";
        this.cpf = "";
        this.telefone = "";
        this.senha = "";
    }

    // Construtor com parâmetros
    public Recepcionista(String nome, String cpf, String telefone, String senha) {
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.senha = senha;
    }

    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    // Método mostrar
    public void mostrar() {
        System.out.println(">>>>> Recepcionista <<<<<");
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Telefone: " + telefone);
        System.out.println("Senha: " + senha);
    }

    // Método acessar
    public void acessar() {
        System.out.println("Recepcionista " + nome + " acessou o sistema.");
    }

    // Sobrescrevendo toString para facilitar exibição
    @Override
    public String toString() {
        return "Recepcionista [Nome=" + nome + ", CPF=" + cpf + ", Telefone=" + telefone + "]";
    }
}
