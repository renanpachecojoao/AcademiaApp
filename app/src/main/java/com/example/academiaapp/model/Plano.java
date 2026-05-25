package com.example.academiaapp.model;

/**
 * Classe Model que representa um Plano disponível na academia.
 */
public class Plano {

    private int id;
    private String nome;
    private double valorMensal;
    private String beneficios;
    private int duracao; // duração em meses

    public Plano() {}

    public Plano(int id, String nome, double valorMensal, String beneficios, int duracao) {
        this.id = id;
        this.nome = nome;
        this.valorMensal = valorMensal;
        this.beneficios = beneficios;
        this.duracao = duracao;
    }

    // --- Getters e Setters ---

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getValorMensal() { return valorMensal; }
    public void setValorMensal(double valorMensal) { this.valorMensal = valorMensal; }

    public String getBeneficios() { return beneficios; }
    public void setBeneficios(String beneficios) { this.beneficios = beneficios; }

    public int getDuracao() { return duracao; }
    public void setDuracao(int duracao) { this.duracao = duracao; }

    // Usado para exibir o nome nos Spinners (dropdowns)
    @Override
    public String toString() {
        return nome;
    }
}
