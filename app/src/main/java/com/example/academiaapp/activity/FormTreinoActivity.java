package com.example.academiaapp.activity;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.academiaapp.R;
import com.example.academiaapp.database.DatabaseHelper;
import com.example.academiaapp.model.Aluno;
import com.example.academiaapp.model.Instrutor;
import com.example.academiaapp.model.Treino;
import java.util.List;

public class FormTreinoActivity extends AppCompatActivity {
    private EditText etNome, etExercicios, etFrequencia, etDuracao;
    private Spinner spinnerAluno, spinnerInstrutor;
    private Button btnSalvar;
    private DatabaseHelper db;
    private List<Aluno> listaAlunos;
    private List<Instrutor> listaInstrutores;
    private int treinoId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_treino);
        db = new DatabaseHelper(this);
        etNome          = findViewById(R.id.etNomeTreino);
        etExercicios    = findViewById(R.id.etExercicios);
        etFrequencia    = findViewById(R.id.etFrequencia);
        etDuracao       = findViewById(R.id.etDuracaoTreino);
        spinnerAluno    = findViewById(R.id.spinnerAlunoTreino);
        spinnerInstrutor = findViewById(R.id.spinnerInstrutorTreino);
        btnSalvar       = findViewById(R.id.btnSalvarTreino);

        listaAlunos = db.listarAlunos();
        listaInstrutores = db.listarInstrutores();

        ArrayAdapter<Aluno> adpAluno = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, listaAlunos);
        adpAluno.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerAluno.setAdapter(adpAluno);

        ArrayAdapter<Instrutor> adpInst = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, listaInstrutores);
        adpInst.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerInstrutor.setAdapter(adpInst);

        treinoId = getIntent().getIntExtra("treino_id", -1);
        if (treinoId != -1) {
            Treino t = db.buscarTreinoPorId(treinoId);
            if (t != null) {
                etNome.setText(t.getNome());
                etExercicios.setText(t.getExercicios());
                etFrequencia.setText(String.valueOf(t.getFrequenciaSemanal()));
                etDuracao.setText(String.valueOf(t.getDuracao()));
                for (int i = 0; i < listaAlunos.size(); i++) {
                    if (listaAlunos.get(i).getId() == t.getAlunoId()) { spinnerAluno.setSelection(i); break; }
                }
                for (int i = 0; i < listaInstrutores.size(); i++) {
                    if (listaInstrutores.get(i).getId() == t.getInstrutorId()) { spinnerInstrutor.setSelection(i); break; }
                }
            }
            setTitle("Editar Treino");
        } else {
            setTitle("Novo Treino");
        }
        btnSalvar.setOnClickListener(v -> salvar());
    }

    private void salvar() {
        String nome = etNome.getText().toString().trim();
        if (nome.isEmpty()) { etNome.setError("Informe o nome"); return; }
        int alunoId = listaAlunos.isEmpty() ? 0 : listaAlunos.get(spinnerAluno.getSelectedItemPosition()).getId();
        int instId  = listaInstrutores.isEmpty() ? 0 : listaInstrutores.get(spinnerInstrutor.getSelectedItemPosition()).getId();
        Treino t = new Treino();
        t.setNome(nome);
        t.setAlunoId(alunoId);
        t.setInstrutorId(instId);
        t.setExercicios(etExercicios.getText().toString());
        t.setFrequenciaSemanal(Integer.parseInt(etFrequencia.getText().toString().isEmpty() ? "0" : etFrequencia.getText().toString()));
        t.setDuracao(Integer.parseInt(etDuracao.getText().toString().isEmpty() ? "0" : etDuracao.getText().toString()));
        boolean sucesso;
        if (treinoId == -1) { sucesso = db.inserirTreino(t); }
        else { t.setId(treinoId); sucesso = db.atualizarTreino(t); }
        Toast.makeText(this, sucesso ? "Salvo!" : "Erro.", Toast.LENGTH_SHORT).show();
        if (sucesso) finish();
    }
}
