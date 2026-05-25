package com.example.academiaapp.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.academiaapp.model.Aluno;
import com.example.academiaapp.model.AulaColetiva;
import com.example.academiaapp.model.Avaliacao;
import com.example.academiaapp.model.Instrutor;
import com.example.academiaapp.model.Plano;
import com.example.academiaapp.model.Treino;

import java.util.ArrayList;
import java.util.List;

/**
 * DatabaseHelper é a classe central de banco de dados.
 * Ela cria o banco SQLite, as tabelas e fornece todos os métodos CRUD.
 *
 * Extende SQLiteOpenHelper — padrão Android para gerenciar banco local.
 */
public class DatabaseHelper extends SQLiteOpenHelper {

    // Nome e versão do banco de dados
    private static final String DATABASE_NAME = "academia.db";
    private static final int DATABASE_VERSION = 2;

    // ---- Nomes das tabelas ----
    private static final String TABLE_PLANOS      = "planos";
    private static final String TABLE_ALUNOS      = "alunos";
    private static final String TABLE_INSTRUTORES = "instrutores";
    private static final String TABLE_TREINOS     = "treinos";
    private static final String TABLE_AVALIACOES  = "avaliacoes";
    private static final String TABLE_AULAS       = "aulas_coletivas";

    // ---- Coluna ID comum ----
    private static final String COL_ID = "id";

    // ---- Colunas: PLANOS ----
    private static final String COL_PLANO_NOME    = "nome";
    private static final String COL_PLANO_VALOR   = "valor_mensal";
    private static final String COL_PLANO_BENEF   = "beneficios";
    private static final String COL_PLANO_DURACAO = "duracao";

    // ---- Colunas: ALUNOS ----
    private static final String COL_ALUNO_NOME     = "nome";
    private static final String COL_ALUNO_IDADE    = "idade";
    private static final String COL_ALUNO_PESO     = "peso";
    private static final String COL_ALUNO_ALTURA   = "altura";
    private static final String COL_ALUNO_OBJETIVO = "objetivo";
    private static final String COL_ALUNO_TEL      = "telefone";
    private static final String COL_ALUNO_PLANO    = "plano_id";

    // ---- Colunas: INSTRUTORES ----
    private static final String COL_INST_NOME        = "nome";
    private static final String COL_INST_ESPEC       = "especialidade";
    private static final String COL_INST_TEL         = "telefone";
    private static final String COL_INST_MODALIDADE  = "modalidade";

    // ---- Colunas: TREINOS ----
    private static final String COL_TREINO_NOME      = "nome";
    private static final String COL_TREINO_ALUNO     = "aluno_id";
    private static final String COL_TREINO_INSTRUTOR = "instrutor_id";
    private static final String COL_TREINO_EXERC     = "exercicios";
    private static final String COL_TREINO_FREQ      = "frequencia_semanal";
    private static final String COL_TREINO_DURACAO   = "duracao";

    // ---- Colunas: AVALIACOES ----
    private static final String COL_AVAL_ALUNO     = "aluno_id";
    private static final String COL_AVAL_INSTRUTOR = "instrutor_id";
    private static final String COL_AVAL_PESO      = "peso";
    private static final String COL_AVAL_IMC       = "imc";
    private static final String COL_AVAL_GORDURA   = "percentual_gordura";
    private static final String COL_AVAL_OBS       = "observacoes";
    private static final String COL_AVAL_DATA      = "data_avaliacao";

    // ---- Colunas: AULAS COLETIVAS ----
    private static final String COL_AULA_MODALIDADE = "modalidade";
    private static final String COL_AULA_HORARIO    = "horario";
    private static final String COL_AULA_INSTRUTOR  = "instrutor_id";
    private static final String COL_AULA_TURMA      = "turma";
    private static final String COL_AULA_MAX        = "max_alunos";

    // ======================================================
    // Construtor — Context é necessário para criar o banco
    // ======================================================
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // ======================================================
    // onCreate: chamado apenas UMA vez ao criar o banco
    // Aqui criamos todas as tabelas
    // ======================================================
    @Override
    public void onCreate(SQLiteDatabase db) {

        // Tabela PLANOS
        db.execSQL("CREATE TABLE " + TABLE_PLANOS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_PLANO_NOME + " TEXT NOT NULL, " +
                COL_PLANO_VALOR + " REAL, " +
                COL_PLANO_BENEF + " TEXT, " +
                COL_PLANO_DURACAO + " INTEGER)");

        // Tabela ALUNOS — referencia planos via plano_id
        db.execSQL("CREATE TABLE " + TABLE_ALUNOS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_ALUNO_NOME + " TEXT NOT NULL, " +
                COL_ALUNO_IDADE + " INTEGER, " +
                COL_ALUNO_PESO + " REAL, " +
                COL_ALUNO_ALTURA + " REAL, " +
                COL_ALUNO_OBJETIVO + " TEXT, " +
                COL_ALUNO_TEL + " TEXT, " +
                COL_ALUNO_PLANO + " INTEGER, " +
                "FOREIGN KEY(" + COL_ALUNO_PLANO + ") REFERENCES " + TABLE_PLANOS + "(" + COL_ID + "))");

        // Tabela INSTRUTORES
        db.execSQL("CREATE TABLE " + TABLE_INSTRUTORES + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_INST_NOME + " TEXT NOT NULL, " +
                COL_INST_ESPEC + " TEXT, " +
                COL_INST_TEL + " TEXT, " +
                COL_INST_MODALIDADE + " TEXT)");

        // Tabela TREINOS — referencia alunos e instrutores
        db.execSQL("CREATE TABLE " + TABLE_TREINOS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_TREINO_NOME + " TEXT NOT NULL, " +
                COL_TREINO_ALUNO + " INTEGER, " +
                COL_TREINO_INSTRUTOR + " INTEGER, " +
                COL_TREINO_EXERC + " TEXT, " +
                COL_TREINO_FREQ + " INTEGER, " +
                COL_TREINO_DURACAO + " INTEGER, " +
                "FOREIGN KEY(" + COL_TREINO_ALUNO + ") REFERENCES " + TABLE_ALUNOS + "(" + COL_ID + "), " +
                "FOREIGN KEY(" + COL_TREINO_INSTRUTOR + ") REFERENCES " + TABLE_INSTRUTORES + "(" + COL_ID + "))");

        // Tabela AVALIACOES
        db.execSQL("CREATE TABLE " + TABLE_AVALIACOES + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_AVAL_ALUNO + " INTEGER, " +
                COL_AVAL_INSTRUTOR + " INTEGER, " +
                COL_AVAL_PESO + " REAL, " +
                COL_AVAL_IMC + " REAL, " +
                COL_AVAL_GORDURA + " REAL, " +
                COL_AVAL_OBS + " TEXT, " +
                COL_AVAL_DATA + " TEXT, " +
                "FOREIGN KEY(" + COL_AVAL_ALUNO + ") REFERENCES " + TABLE_ALUNOS + "(" + COL_ID + "), " +
                "FOREIGN KEY(" + COL_AVAL_INSTRUTOR + ") REFERENCES " + TABLE_INSTRUTORES + "(" + COL_ID + "))");

        // Tabela AULAS COLETIVAS
        db.execSQL("CREATE TABLE " + TABLE_AULAS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_AULA_MODALIDADE + " TEXT, " +
                COL_AULA_HORARIO + " TEXT, " +
                COL_AULA_INSTRUTOR + " INTEGER, " +
                COL_AULA_TURMA + " TEXT, " +
                COL_AULA_MAX + " INTEGER, " +
                "FOREIGN KEY(" + COL_AULA_INSTRUTOR + ") REFERENCES " + TABLE_INSTRUTORES + "(" + COL_ID + "))");
    }

    // ======================================================
    // onUpgrade: chamado quando DATABASE_VERSION aumenta
    // ======================================================
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Descarta tabelas antigas e recria (simples para ambiente acadêmico)
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_AULAS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_AVALIACOES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TREINOS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INSTRUTORES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ALUNOS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PLANOS);
        onCreate(db);
    }

    // ==============================================================
    //  CRUD — PLANOS
    // ==============================================================

    /** Insere um novo plano no banco */
    public boolean inserirPlano(Plano p) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_PLANO_NOME, p.getNome());
        cv.put(COL_PLANO_VALOR, p.getValorMensal());
        cv.put(COL_PLANO_BENEF, p.getBeneficios());
        cv.put(COL_PLANO_DURACAO, p.getDuracao());
        long result = db.insert(TABLE_PLANOS, null, cv);
        db.close();
        return result != -1; // -1 indica erro
    }

    /** Retorna todos os planos cadastrados */
    public List<Plano> listarPlanos() {
        List<Plano> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_PLANOS, null);
        if (cursor.moveToFirst()) {
            do {
                Plano p = new Plano(
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_PLANO_NOME)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(COL_PLANO_VALOR)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_PLANO_BENEF)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_PLANO_DURACAO))
                );
                lista.add(p);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }

    /** Atualiza um plano existente */
    public boolean atualizarPlano(Plano p) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_PLANO_NOME, p.getNome());
        cv.put(COL_PLANO_VALOR, p.getValorMensal());
        cv.put(COL_PLANO_BENEF, p.getBeneficios());
        cv.put(COL_PLANO_DURACAO, p.getDuracao());
        int rows = db.update(TABLE_PLANOS, cv, COL_ID + "=?", new String[]{String.valueOf(p.getId())});
        db.close();
        return rows > 0;
    }

    /** Exclui um plano pelo ID */
    public boolean excluirPlano(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(TABLE_PLANOS, COL_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
        return rows > 0;
    }

    /** Busca um plano pelo ID */
    public Plano buscarPlanoPorId(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_PLANOS + " WHERE " + COL_ID + "=?",
                new String[]{String.valueOf(id)});
        Plano p = null;
        if (cursor.moveToFirst()) {
            p = new Plano(
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_PLANO_NOME)),
                    cursor.getDouble(cursor.getColumnIndexOrThrow(COL_PLANO_VALOR)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_PLANO_BENEF)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_PLANO_DURACAO))
            );
        }
        cursor.close();
        db.close();
        return p;
    }

    // ==============================================================
    //  CRUD — ALUNOS
    // ==============================================================

    public boolean inserirAluno(Aluno a) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_ALUNO_NOME, a.getNome());
        cv.put(COL_ALUNO_IDADE, a.getIdade());
        cv.put(COL_ALUNO_PESO, a.getPeso());
        cv.put(COL_ALUNO_ALTURA, a.getAltura());
        cv.put(COL_ALUNO_OBJETIVO, a.getObjetivo());
        cv.put(COL_ALUNO_TEL, a.getTelefone());
        cv.put(COL_ALUNO_PLANO, a.getPlanoId());
        long result = db.insert(TABLE_ALUNOS, null, cv);
        db.close();
        return result != -1;
    }

    public List<Aluno> listarAlunos() {
        List<Aluno> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_ALUNOS, null);
        if (cursor.moveToFirst()) {
            do {
                Aluno a = new Aluno(
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_ALUNO_NOME)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_ALUNO_IDADE)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(COL_ALUNO_PESO)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(COL_ALUNO_ALTURA)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_ALUNO_OBJETIVO)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_ALUNO_TEL)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_ALUNO_PLANO))
                );
                lista.add(a);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }

    public boolean atualizarAluno(Aluno a) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_ALUNO_NOME, a.getNome());
        cv.put(COL_ALUNO_IDADE, a.getIdade());
        cv.put(COL_ALUNO_PESO, a.getPeso());
        cv.put(COL_ALUNO_ALTURA, a.getAltura());
        cv.put(COL_ALUNO_OBJETIVO, a.getObjetivo());
        cv.put(COL_ALUNO_TEL, a.getTelefone());
        cv.put(COL_ALUNO_PLANO, a.getPlanoId());
        int rows = db.update(TABLE_ALUNOS, cv, COL_ID + "=?", new String[]{String.valueOf(a.getId())});
        db.close();
        return rows > 0;
    }

    public boolean excluirAluno(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(TABLE_ALUNOS, COL_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
        return rows > 0;
    }

    public Aluno buscarAlunoPorId(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_ALUNOS + " WHERE " + COL_ID + "=?",
                new String[]{String.valueOf(id)});
        Aluno a = null;
        if (cursor.moveToFirst()) {
            a = new Aluno(
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_ALUNO_NOME)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_ALUNO_IDADE)),
                    cursor.getDouble(cursor.getColumnIndexOrThrow(COL_ALUNO_PESO)),
                    cursor.getDouble(cursor.getColumnIndexOrThrow(COL_ALUNO_ALTURA)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_ALUNO_OBJETIVO)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_ALUNO_TEL)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_ALUNO_PLANO))
            );
        }
        cursor.close();
        db.close();
        return a;
    }

    // ==============================================================
    //  CRUD — INSTRUTORES
    // ==============================================================

    public boolean inserirInstrutor(Instrutor i) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_INST_NOME, i.getNome());
        cv.put(COL_INST_ESPEC, i.getEspecialidade());
        cv.put(COL_INST_TEL, i.getTelefone());
        cv.put(COL_INST_MODALIDADE, i.getModalidade());
        long result = db.insert(TABLE_INSTRUTORES, null, cv);
        db.close();
        return result != -1;
    }

    public List<Instrutor> listarInstrutores() {
        List<Instrutor> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_INSTRUTORES, null);
        if (cursor.moveToFirst()) {
            do {
                Instrutor i = new Instrutor(
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_INST_NOME)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_INST_ESPEC)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_INST_TEL)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_INST_MODALIDADE))
                );
                lista.add(i);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }

    public boolean atualizarInstrutor(Instrutor i) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_INST_NOME, i.getNome());
        cv.put(COL_INST_ESPEC, i.getEspecialidade());
        cv.put(COL_INST_TEL, i.getTelefone());
        cv.put(COL_INST_MODALIDADE, i.getModalidade());
        int rows = db.update(TABLE_INSTRUTORES, cv, COL_ID + "=?", new String[]{String.valueOf(i.getId())});
        db.close();
        return rows > 0;
    }

    public boolean excluirInstrutor(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(TABLE_INSTRUTORES, COL_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
        return rows > 0;
    }

    public Instrutor buscarInstrutorPorId(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_INSTRUTORES + " WHERE " + COL_ID + "=?",
                new String[]{String.valueOf(id)});
        Instrutor i = null;
        if (cursor.moveToFirst()) {
            i = new Instrutor(
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_INST_NOME)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_INST_ESPEC)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_INST_TEL)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_INST_MODALIDADE))
            );
        }
        cursor.close();
        db.close();
        return i;
    }

    // ==============================================================
    //  CRUD — TREINOS
    // ==============================================================

    public boolean inserirTreino(Treino t) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_TREINO_NOME, t.getNome());
        cv.put(COL_TREINO_ALUNO, t.getAlunoId());
        cv.put(COL_TREINO_INSTRUTOR, t.getInstrutorId());
        cv.put(COL_TREINO_EXERC, t.getExercicios());
        cv.put(COL_TREINO_FREQ, t.getFrequenciaSemanal());
        cv.put(COL_TREINO_DURACAO, t.getDuracao());
        long result = db.insert(TABLE_TREINOS, null, cv);
        db.close();
        return result != -1;
    }

    public List<Treino> listarTreinos() {
        List<Treino> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_TREINOS, null);
        if (cursor.moveToFirst()) {
            do {
                Treino t = new Treino(
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_TREINO_NOME)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_TREINO_ALUNO)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_TREINO_INSTRUTOR)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_TREINO_EXERC)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_TREINO_FREQ)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_TREINO_DURACAO))
                );
                lista.add(t);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }

    public boolean atualizarTreino(Treino t) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_TREINO_NOME, t.getNome());
        cv.put(COL_TREINO_ALUNO, t.getAlunoId());
        cv.put(COL_TREINO_INSTRUTOR, t.getInstrutorId());
        cv.put(COL_TREINO_EXERC, t.getExercicios());
        cv.put(COL_TREINO_FREQ, t.getFrequenciaSemanal());
        cv.put(COL_TREINO_DURACAO, t.getDuracao());
        int rows = db.update(TABLE_TREINOS, cv, COL_ID + "=?", new String[]{String.valueOf(t.getId())});
        db.close();
        return rows > 0;
    }

    public boolean excluirTreino(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(TABLE_TREINOS, COL_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
        return rows > 0;
    }

    public Treino buscarTreinoPorId(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_TREINOS + " WHERE " + COL_ID + "=?",
                new String[]{String.valueOf(id)});
        Treino t = null;
        if (cursor.moveToFirst()) {
            t = new Treino(
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_TREINO_NOME)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_TREINO_ALUNO)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_TREINO_INSTRUTOR)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_TREINO_EXERC)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_TREINO_FREQ)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_TREINO_DURACAO))
            );
        }
        cursor.close();
        db.close();
        return t;
    }

    // ==============================================================
    //  CRUD — AVALIACOES
    // ==============================================================

    public boolean inserirAvaliacao(Avaliacao av) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_AVAL_ALUNO, av.getAlunoId());
        cv.put(COL_AVAL_INSTRUTOR, av.getInstrutorId());
        cv.put(COL_AVAL_PESO, av.getPeso());
        cv.put(COL_AVAL_IMC, av.getImc());
        cv.put(COL_AVAL_GORDURA, av.getPercentualGordura());
        cv.put(COL_AVAL_OBS, av.getObservacoes());
        cv.put(COL_AVAL_DATA, av.getDataAvaliacao());
        long result = db.insert(TABLE_AVALIACOES, null, cv);
        db.close();
        return result != -1;
    }

    public List<Avaliacao> listarAvaliacoes() {
        List<Avaliacao> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_AVALIACOES, null);
        if (cursor.moveToFirst()) {
            do {
                Avaliacao av = new Avaliacao(
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_AVAL_ALUNO)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_AVAL_INSTRUTOR)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(COL_AVAL_PESO)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(COL_AVAL_IMC)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(COL_AVAL_GORDURA)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_AVAL_OBS)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_AVAL_DATA))
                );
                lista.add(av);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }

    public boolean atualizarAvaliacao(Avaliacao av) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_AVAL_ALUNO, av.getAlunoId());
        cv.put(COL_AVAL_INSTRUTOR, av.getInstrutorId());
        cv.put(COL_AVAL_PESO, av.getPeso());
        cv.put(COL_AVAL_IMC, av.getImc());
        cv.put(COL_AVAL_GORDURA, av.getPercentualGordura());
        cv.put(COL_AVAL_OBS, av.getObservacoes());
        cv.put(COL_AVAL_DATA, av.getDataAvaliacao());
        int rows = db.update(TABLE_AVALIACOES, cv, COL_ID + "=?", new String[]{String.valueOf(av.getId())});
        db.close();
        return rows > 0;
    }

    public boolean excluirAvaliacao(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(TABLE_AVALIACOES, COL_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
        return rows > 0;
    }

    public Avaliacao buscarAvaliacaoPorId(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_AVALIACOES + " WHERE " + COL_ID + "=?",
                new String[]{String.valueOf(id)});
        Avaliacao av = null;
        if (cursor.moveToFirst()) {
            av = new Avaliacao(
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_AVAL_ALUNO)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_AVAL_INSTRUTOR)),
                    cursor.getDouble(cursor.getColumnIndexOrThrow(COL_AVAL_PESO)),
                    cursor.getDouble(cursor.getColumnIndexOrThrow(COL_AVAL_IMC)),
                    cursor.getDouble(cursor.getColumnIndexOrThrow(COL_AVAL_GORDURA)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_AVAL_OBS)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_AVAL_DATA))
            );
        }
        cursor.close();
        db.close();
        return av;
    }

    // ==============================================================
    //  CRUD — AULAS COLETIVAS
    // ==============================================================

    public boolean inserirAulaColetiva(AulaColetiva ac) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_AULA_MODALIDADE, ac.getModalidade());
        cv.put(COL_AULA_HORARIO, ac.getHorario());
        cv.put(COL_AULA_INSTRUTOR, ac.getInstrutorId());
        cv.put(COL_AULA_TURMA, ac.getTurma());
        cv.put(COL_AULA_MAX, ac.getMaxAlunos());
        long result = db.insert(TABLE_AULAS, null, cv);
        db.close();
        return result != -1;
    }

    public List<AulaColetiva> listarAulasColetivas() {
        List<AulaColetiva> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_AULAS, null);
        if (cursor.moveToFirst()) {
            do {
                AulaColetiva ac = new AulaColetiva(
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_AULA_MODALIDADE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_AULA_HORARIO)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_AULA_INSTRUTOR)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_AULA_TURMA)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_AULA_MAX))
                );
                lista.add(ac);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }

    public boolean atualizarAulaColetiva(AulaColetiva ac) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_AULA_MODALIDADE, ac.getModalidade());
        cv.put(COL_AULA_HORARIO, ac.getHorario());
        cv.put(COL_AULA_INSTRUTOR, ac.getInstrutorId());
        cv.put(COL_AULA_TURMA, ac.getTurma());
        cv.put(COL_AULA_MAX, ac.getMaxAlunos());
        int rows = db.update(TABLE_AULAS, cv, COL_ID + "=?", new String[]{String.valueOf(ac.getId())});
        db.close();
        return rows > 0;
    }

    public boolean excluirAulaColetiva(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(TABLE_AULAS, COL_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
        return rows > 0;
    }

    public AulaColetiva buscarAulaColetivaPorId(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_AULAS + " WHERE " + COL_ID + "=?",
                new String[]{String.valueOf(id)});
        AulaColetiva ac = null;
        if (cursor.moveToFirst()) {
            ac = new AulaColetiva(
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_AULA_MODALIDADE)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_AULA_HORARIO)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_AULA_INSTRUTOR)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_AULA_TURMA)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_AULA_MAX))
            );
        }
        cursor.close();
        db.close();
        return ac;
    }
}
