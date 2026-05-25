package com.example.academiaapp.model;

/**
 * Classe Model que representa um Treino vinculado a um Aluno e Instrutor.
 */
public class Treino {

    private int id;
    private String nome;
    private int alunoId;       // FK para tabela alunos
    private int instrutorId;   // FK para tabela instrutores
    private String exercicios;
    private int frequenciaSemanal;
    private int duracao; // duração em minutos

    public Treino() {}

    public Treino(int id, String nome, int alunoId, int instrutorId,
                  String exercicios, int frequenciaSemanal, int duracao) {
        this.id = id;
        this.nome = nome;
        this.alunoId = alunoId;
        this.instrutorId = instrutorId;
        this.exercicios = exercicios;
        this.frequenciaSemanal = frequenciaSemanal;
        this.duracao = duracao;
    }

    // --- Getters e Setters ---

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getAlunoId() { return alunoId; }
    public void setAlunoId(int alunoId) { this.alunoId = alunoId; }

    public int getInstrutorId() { return instrutorId; }
    public void setInstrutorId(int instrutorId) { this.instrutorId = instrutorId; }

    public String getExercicios() { return exercicios; }
    public void setExercicios(String exercicios) { this.exercicios = exercicios; }

    public int getFrequenciaSemanal() { return frequenciaSemanal; }
    public void setFrequenciaSemanal(int frequenciaSemanal) { this.frequenciaSemanal = frequenciaSemanal; }

    public int getDuracao() { return duracao; }
    public void setDuracao(int duracao) { this.duracao = duracao; }
}
