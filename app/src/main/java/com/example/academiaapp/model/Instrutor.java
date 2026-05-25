package com.example.academiaapp.model;

/**
 * Classe Model que representa um Instrutor da academia.
 */
public class Instrutor {

    private int id;
    private String nome;
    private String especialidade;
    private String telefone;
    private String modalidade;

    public Instrutor() {}

    public Instrutor(int id, String nome, String especialidade, String telefone, String modalidade) {
        this.id = id;
        this.nome = nome;
        this.especialidade = especialidade;
        this.telefone = telefone;
        this.modalidade = modalidade;
    }

    // --- Getters e Setters ---

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getModalidade() { return modalidade; }
    public void setModalidade(String modalidade) { this.modalidade = modalidade; }

    // Usado para exibir o nome nos Spinners
    @Override
    public String toString() {
        return nome;
    }
}
