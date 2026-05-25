package com.example.academiaapp.activity;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.academiaapp.R;
import com.example.academiaapp.database.DatabaseHelper;
import com.example.academiaapp.model.Instrutor;

public class FormInstrutorActivity extends AppCompatActivity {
    private EditText etNome, etEspecialidade, etTelefone, etModalidade;
    private Button btnSalvar;
    private DatabaseHelper db;
    private int instrutorId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_instrutor);
        db = new DatabaseHelper(this);
        etNome          = findViewById(R.id.etNomeInstrutor);
        etEspecialidade = findViewById(R.id.etEspecialidadeInstrutor);
        etTelefone      = findViewById(R.id.etTelefoneInstrutor);
        etModalidade    = findViewById(R.id.etModalidadeInstrutor);
        btnSalvar       = findViewById(R.id.btnSalvarInstrutor);

        instrutorId = getIntent().getIntExtra("instrutor_id", -1);
        if (instrutorId != -1) {
            Instrutor i = db.buscarInstrutorPorId(instrutorId);
            if (i != null) {
                etNome.setText(i.getNome());
                etEspecialidade.setText(i.getEspecialidade());
                etTelefone.setText(i.getTelefone());
                etModalidade.setText(i.getModalidade());
            }
            setTitle("Editar Instrutor");
        } else {
            setTitle("Novo Instrutor");
        }
        btnSalvar.setOnClickListener(v -> salvar());
    }

    private void salvar() {
        String nome = etNome.getText().toString().trim();
        if (nome.isEmpty()) { etNome.setError("Informe o nome"); return; }
        Instrutor i = new Instrutor();
        i.setNome(nome);
        i.setEspecialidade(etEspecialidade.getText().toString());
        i.setTelefone(etTelefone.getText().toString());
        i.setModalidade(etModalidade.getText().toString());
        boolean sucesso;
        if (instrutorId == -1) { sucesso = db.inserirInstrutor(i); }
        else { i.setId(instrutorId); sucesso = db.atualizarInstrutor(i); }
        Toast.makeText(this, sucesso ? "Salvo!" : "Erro.", Toast.LENGTH_SHORT).show();
        if (sucesso) finish();
    }
}
