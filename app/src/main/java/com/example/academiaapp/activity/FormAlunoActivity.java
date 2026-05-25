package com.example.academiaapp.activity;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.academiaapp.R;
import com.example.academiaapp.database.DatabaseHelper;
import com.example.academiaapp.model.Aluno;
import com.example.academiaapp.model.Plano;
import java.util.List;

/** Formulario para cadastrar ou editar um Aluno */
public class FormAlunoActivity extends AppCompatActivity {

    private EditText etNome, etIdade, etPeso, etAltura, etObjetivo, etTelefone;
    private Spinner spinnerPlano;
    private Button btnSalvar;
    private DatabaseHelper db;
    private List<Plano> listaPlanos;
    private int alunoId = -1; // -1 = novo cadastro

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_aluno);

        db = new DatabaseHelper(this);

        etNome     = findViewById(R.id.etNomeAluno);
        etIdade    = findViewById(R.id.etIdadeAluno);
        etPeso     = findViewById(R.id.etPesoAluno);
        etAltura   = findViewById(R.id.etAlturaAluno);
        etObjetivo = findViewById(R.id.etObjetivoAluno);
        etTelefone = findViewById(R.id.etTelefoneAluno);
        spinnerPlano = findViewById(R.id.spinnerPlanoAluno);
        btnSalvar  = findViewById(R.id.btnSalvarAluno);

        // Carrega planos no Spinner
        listaPlanos = db.listarPlanos();
        ArrayAdapter<Plano> adapterPlano = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, listaPlanos);
        adapterPlano.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPlano.setAdapter(adapterPlano);

        // Se recebeu um ID, estamos editando — carrega os dados
        alunoId = getIntent().getIntExtra("aluno_id", -1);
        if (alunoId != -1) {
            carregarDadosAluno(alunoId);
            setTitle("Editar Aluno");
        } else {
            setTitle("Novo Aluno");
        }

        btnSalvar.setOnClickListener(v -> salvar());
    }

    private void carregarDadosAluno(int id) {
        Aluno a = db.buscarAlunoPorId(id);
        if (a != null) {
            etNome.setText(a.getNome());
            etIdade.setText(String.valueOf(a.getIdade()));
            etPeso.setText(String.valueOf(a.getPeso()));
            etAltura.setText(String.valueOf(a.getAltura()));
            etObjetivo.setText(a.getObjetivo());
            etTelefone.setText(a.getTelefone());
            // Seleciona o plano correto no Spinner
            for (int i = 0; i < listaPlanos.size(); i++) {
                if (listaPlanos.get(i).getId() == a.getPlanoId()) {
                    spinnerPlano.setSelection(i);
                    break;
                }
            }
        }
    }

    private void salvar() {
        String nome = etNome.getText().toString().trim();
        if (nome.isEmpty()) {
            etNome.setError("Informe o nome");
            return;
        }

        int planoId = listaPlanos.isEmpty() ? 0 :
                listaPlanos.get(spinnerPlano.getSelectedItemPosition()).getId();

        Aluno a = new Aluno();
        a.setNome(nome);
        a.setIdade(Integer.parseInt(etIdade.getText().toString().isEmpty() ? "0" : etIdade.getText().toString()));
        a.setPeso(Double.parseDouble(etPeso.getText().toString().isEmpty() ? "0" : etPeso.getText().toString()));
        a.setAltura(Double.parseDouble(etAltura.getText().toString().isEmpty() ? "0" : etAltura.getText().toString()));
        a.setObjetivo(etObjetivo.getText().toString());
        a.setTelefone(etTelefone.getText().toString());
        a.setPlanoId(planoId);

        boolean sucesso;
        if (alunoId == -1) {
            sucesso = db.inserirAluno(a);
        } else {
            a.setId(alunoId);
            sucesso = db.atualizarAluno(a);
        }

        if (sucesso) {
            Toast.makeText(this, "Salvo com sucesso!", Toast.LENGTH_SHORT).show();
            finish(); // volta para a lista
        } else {
            Toast.makeText(this, "Erro ao salvar.", Toast.LENGTH_SHORT).show();
        }
    }
}
