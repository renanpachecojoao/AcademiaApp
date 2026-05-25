package com.example.academiaapp.model;

/**
 * Classe Model que representa uma Aula Coletiva agendada na academia.
 */
public class AulaColetiva {

    private int id;
    private String modalidade;
    private String horario;
    private int instrutorId;  // FK para tabela instrutores
    private String turma;
    private int maxAlunos;

    public AulaColetiva() {}

    public AulaColetiva(int id, String modalidade, String horario,
                        int instrutorId, String turma, int maxAlunos) {
        this.id = id;
        this.modalidade = modalidade;
        this.horario = horario;
        this.instrutorId = instrutorId;
        this.turma = turma;
        this.maxAlunos = maxAlunos;
    }

    // --- Getters e Setters ---

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getModalidade() { return modalidade; }
    public void setModalidade(String modalidade) { this.modalidade = modalidade; }

    public String getHorario() { return horario; }
    public void setHorario(String horario) { this.horario = horario; }

    public int getInstrutorId() { return instrutorId; }
    public void setInstrutorId(int instrutorId) { this.instrutorId = instrutorId; }

    public String getTurma() { return turma; }
    public void setTurma(String turma) { this.turma = turma; }

    public int getMaxAlunos() { return maxAlunos; }
    public void setMaxAlunos(int maxAlunos) { this.maxAlunos = maxAlunos; }
}
