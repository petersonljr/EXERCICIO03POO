package com.fatec.ads;

public class Medico {
    // Atributos privados
    private String nome;
    private String crm;
    private String telefone;
    private String especialidade;
    private String senha;

    // Construtor sem parâmetros
    public Medico() {
        this.nome = "";
        this.crm = "";
        this.telefone = "";
        this.especialidade = "";
        this.senha = "";
    }

    // Construtor com parâmetros
    public Medico(String nome, String crm, String telefone, String especialidade, String senha) {
        this.nome = nome;
        this.crm = crm;
        this.telefone = telefone;
        this.especialidade = especialidade;
        this.senha = senha;
    }

    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCrm() {
        return crm;
    }

    public void setCrm(String crm) {
        this.crm = crm;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    // Método mostrar
    public void mostrar() {
        System.out.println("Nome: " + nome);
        System.out.println("CRM: " + crm);
        System.out.println("Telefone: " + telefone);
        System.out.println("Especialidade: " + especialidade);
        System.out.println("Senha: " + senha);
    }

    // Método acessar
    public void acessar() {
        System.out.println("Médico " + nome + " acessou o sistema.");
    }

    // Sobrescrevendo toString para facilitar exibição
    @Override
    public String toString() {
        return "Medico [Nome=" + nome + ", CRM=" + crm + ", Especialidade=" + especialidade + "]";
    }
}
