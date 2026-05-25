package com.example.academiaapp.model;

/**
 * Classe Model que representa uma Avaliação Física de um Aluno.
 */
public class Avaliacao {

    private int id;
    private int alunoId;       // FK para tabela alunos
    private int instrutorId;   // FK para tabela instrutores
    private double peso;
    private double imc;
    private double percentualGordura;
    private String observacoes;
    private String dataAvaliacao;

    public Avaliacao() {}

    public Avaliacao(int id, int alunoId, int instrutorId, double peso, double imc,
                     double percentualGordura, String observacoes, String dataAvaliacao) {
        this.id = id;
        this.alunoId = alunoId;
        this.instrutorId = instrutorId;
        this.peso = peso;
        this.imc = imc;
        this.percentualGordura = percentualGordura;
        this.observacoes = observacoes;
        this.dataAvaliacao = dataAvaliacao;
    }

    // --- Getters e Setters ---

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getAlunoId() { return alunoId; }
    public void setAlunoId(int alunoId) { this.alunoId = alunoId; }

    public int getInstrutorId() { return instrutorId; }
    public void setInstrutorId(int instrutorId) { this.instrutorId = instrutorId; }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    public double getImc() { return imc; }
    public void setImc(double imc) { this.imc = imc; }

    public double getPercentualGordura() { return percentualGordura; }
    public void setPercentualGordura(double percentualGordura) { this.percentualGordura = percentualGordura; }

    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }

    public String getDataAvaliacao() { return dataAvaliacao; }
    public void setDataAvaliacao(String dataAvaliacao) { this.dataAvaliacao = dataAvaliacao; }
}
