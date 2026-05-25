package com.example.academiaapp.activity;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.academiaapp.R;
import com.example.academiaapp.database.DatabaseHelper;
import com.example.academiaapp.model.Plano;

public class FormPlanoActivity extends AppCompatActivity {
    private EditText etNome, etValor, etBeneficios, etDuracao;
    private Button btnSalvar;
    private DatabaseHelper db;
    private int planoId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_plano);
        db = new DatabaseHelper(this);
        etNome      = findViewById(R.id.etNomePlano);
        etValor     = findViewById(R.id.etValorPlano);
        etBeneficios = findViewById(R.id.etBeneficiosPlano);
        etDuracao   = findViewById(R.id.etDuracaoPlano);
        btnSalvar   = findViewById(R.id.btnSalvarPlano);

        planoId = getIntent().getIntExtra("plano_id", -1);
        if (planoId != -1) {
            Plano p = db.buscarPlanoPorId(planoId);
            if (p != null) {
                etNome.setText(p.getNome());
                etValor.setText(String.valueOf(p.getValorMensal()));
                etBeneficios.setText(p.getBeneficios());
                etDuracao.setText(String.valueOf(p.getDuracao()));
            }
            setTitle("Editar Plano");
        } else {
            setTitle("Novo Plano");
        }

        btnSalvar.setOnClickListener(v -> salvar());
    }

    private void salvar() {
        String nome = etNome.getText().toString().trim();
        if (nome.isEmpty()) { etNome.setError("Informe o nome"); return; }
        Plano p = new Plano();
        p.setNome(nome);
        p.setValorMensal(Double.parseDouble(etValor.getText().toString().isEmpty() ? "0" : etValor.getText().toString()));
        p.setBeneficios(etBeneficios.getText().toString());
        p.setDuracao(Integer.parseInt(etDuracao.getText().toString().isEmpty() ? "0" : etDuracao.getText().toString()));
        boolean sucesso;
        if (planoId == -1) { sucesso = db.inserirPlano(p); }
        else { p.setId(planoId); sucesso = db.atualizarPlano(p); }
        Toast.makeText(this, sucesso ? "Salvo!" : "Erro ao salvar.", Toast.LENGTH_SHORT).show();
        if (sucesso) finish();
    }
}
