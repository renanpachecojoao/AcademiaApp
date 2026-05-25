package com.example.academiaapp.activity;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.academiaapp.R;
import com.example.academiaapp.database.DatabaseHelper;
import com.example.academiaapp.model.Aluno;
import com.example.academiaapp.model.Avaliacao;
import com.example.academiaapp.model.Instrutor;
import java.util.List;

public class FormAvaliacaoActivity extends AppCompatActivity {
    private EditText etPeso, etImc, etGordura, etObs, etData;
    private Spinner spinnerAluno, spinnerInstrutor;
    private Button btnSalvar;
    private DatabaseHelper db;
    private List<Aluno> listaAlunos;
    private List<Instrutor> listaInstrutores;
    private int avaliacaoId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_avaliacao);
        db = new DatabaseHelper(this);
        etPeso           = findViewById(R.id.etPesoAvaliacao);
        etImc            = findViewById(R.id.etImcAvaliacao);
        etGordura        = findViewById(R.id.etGorduraAvaliacao);
        etObs            = findViewById(R.id.etObsAvaliacao);
        etData           = findViewById(R.id.etDataAvaliacao);
        spinnerAluno     = findViewById(R.id.spinnerAlunoAvaliacao);
        spinnerInstrutor = findViewById(R.id.spinnerInstrutorAvaliacao);
        btnSalvar        = findViewById(R.id.btnSalvarAvaliacao);

        listaAlunos = db.listarAlunos();
        listaInstrutores = db.listarInstrutores();

        ArrayAdapter<Aluno> adpA = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, listaAlunos);
        adpA.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerAluno.setAdapter(adpA);

        ArrayAdapter<Instrutor> adpI = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, listaInstrutores);
        adpI.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerInstrutor.setAdapter(adpI);

        avaliacaoId = getIntent().getIntExtra("avaliacao_id", -1);
        if (avaliacaoId != -1) {
            Avaliacao av = db.buscarAvaliacaoPorId(avaliacaoId);
            if (av != null) {
                etPeso.setText(String.valueOf(av.getPeso()));
                etImc.setText(String.valueOf(av.getImc()));
                etGordura.setText(String.valueOf(av.getPercentualGordura()));
                etObs.setText(av.getObservacoes());
                etData.setText(av.getDataAvaliacao());
                for (int i = 0; i < listaAlunos.size(); i++) {
                    if (listaAlunos.get(i).getId() == av.getAlunoId()) { spinnerAluno.setSelection(i); break; }
                }
                for (int i = 0; i < listaInstrutores.size(); i++) {
                    if (listaInstrutores.get(i).getId() == av.getInstrutorId()) { spinnerInstrutor.setSelection(i); break; }
                }
            }
            setTitle("Editar Avaliacao");
        } else {
            setTitle("Nova Avaliacao");
        }
        btnSalvar.setOnClickListener(v -> salvar());
    }

    private void salvar() {
        int alunoId = listaAlunos.isEmpty() ? 0 : listaAlunos.get(spinnerAluno.getSelectedItemPosition()).getId();
        int instId  = listaInstrutores.isEmpty() ? 0 : listaInstrutores.get(spinnerInstrutor.getSelectedItemPosition()).getId();
        Avaliacao av = new Avaliacao();
        av.setAlunoId(alunoId);
        av.setInstrutorId(instId);
        av.setPeso(Double.parseDouble(etPeso.getText().toString().isEmpty() ? "0" : etPeso.getText().toString()));
        av.setImc(Double.parseDouble(etImc.getText().toString().isEmpty() ? "0" : etImc.getText().toString()));
        av.setPercentualGordura(Double.parseDouble(etGordura.getText().toString().isEmpty() ? "0" : etGordura.getText().toString()));
        av.setObservacoes(etObs.getText().toString());
        av.setDataAvaliacao(etData.getText().toString());
        boolean sucesso;
        if (avaliacaoId == -1) { sucesso = db.inserirAvaliacao(av); }
        else { av.setId(avaliacaoId); sucesso = db.atualizarAvaliacao(av); }
        Toast.makeText(this, sucesso ? "Salvo!" : "Erro.", Toast.LENGTH_SHORT).show();
        if (sucesso) finish();
    }
}
