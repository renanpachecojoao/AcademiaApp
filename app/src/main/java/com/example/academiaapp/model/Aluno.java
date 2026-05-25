package com.example.academiaapp.model;

/**
 * Classe Model que representa um Aluno da academia.
 * Cada campo corresponde a uma coluna na tabela do banco de dados.
 */
public class Aluno {

    private int id;
    private String nome;
    private int idade;
    private double peso;
    private double altura;
    private String objetivo;
    private String telefone;
    private int planoId; // Relacionamento com a tabela de Planos

    // Construtor vazio (necessário em alguns contextos)
    public Aluno() {}

    // Construtor com todos os campos
    public Aluno(int id, String nome, int idade, double peso, double altura,
                 String objetivo, String telefone, int planoId) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.peso = peso;
        this.altura = altura;
        this.objetivo = objetivo;
        this.telefone = telefone;
        this.planoId = planoId;
    }

    // --- Getters e Setters ---

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }

    public String getObjetivo() { return objetivo; }
    public void setObjetivo(String objetivo) { this.objetivo = objetivo; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public int getPlanoId() { return planoId; }
    public void setPlanoId(int planoId) { this.planoId = planoId; }
}
