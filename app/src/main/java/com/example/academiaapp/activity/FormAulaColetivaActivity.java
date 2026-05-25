package com.example.academiaapp.activity;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.academiaapp.R;
import com.example.academiaapp.database.DatabaseHelper;
import com.example.academiaapp.model.AulaColetiva;
import com.example.academiaapp.model.Instrutor;
import java.util.List;

public class FormAulaColetivaActivity extends AppCompatActivity {
    private EditText etModalidade, etHorario, etTurma, etMaxAlunos;
    private Spinner spinnerInstrutor;
    private Button btnSalvar;
    private DatabaseHelper db;
    private List<Instrutor> listaInstrutores;
    private int aulaId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_aula_coletiva);
        db = new DatabaseHelper(this);
        etModalidade     = findViewById(R.id.etModalidadeAula);
        etHorario        = findViewById(R.id.etHorarioAula);
        etTurma          = findViewById(R.id.etTurmaAula);
        etMaxAlunos      = findViewById(R.id.etMaxAlunosAula);
        spinnerInstrutor = findViewById(R.id.spinnerInstrutorAula);
        btnSalvar        = findViewById(R.id.btnSalvarAula);

        listaInstrutores = db.listarInstrutores();
        ArrayAdapter<Instrutor> adpI = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, listaInstrutores);
        adpI.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerInstrutor.setAdapter(adpI);

        aulaId = getIntent().getIntExtra("aula_id", -1);
        if (aulaId != -1) {
            AulaColetiva ac = db.buscarAulaColetivaPorId(aulaId);
            if (ac != null) {
                etModalidade.setText(ac.getModalidade());
                etHorario.setText(ac.getHorario());
                etTurma.setText(ac.getTurma());
                etMaxAlunos.setText(String.valueOf(ac.getMaxAlunos()));
                for (int i = 0; i < listaInstrutores.size(); i++) {
                    if (listaInstrutores.get(i).getId() == ac.getInstrutorId()) { spinnerInstrutor.setSelection(i); break; }
                }
            }
            setTitle("Editar Aula");
        } else {
            setTitle("Nova Aula Coletiva");
        }
        btnSalvar.setOnClickListener(v -> salvar());
    }

    private void salvar() {
        String modal = etModalidade.getText().toString().trim();
        if (modal.isEmpty()) { etModalidade.setError("Informe a modalidade"); return; }
        int instId = listaInstrutores.isEmpty() ? 0 : listaInstrutores.get(spinnerInstrutor.getSelectedItemPosition()).getId();
        AulaColetiva ac = new AulaColetiva();
        ac.setModalidade(modal);
        ac.setHorario(etHorario.getText().toString());
        ac.setInstrutorId(instId);
        ac.setTurma(etTurma.getText().toString());
        ac.setMaxAlunos(Integer.parseInt(etMaxAlunos.getText().toString().isEmpty() ? "0" : etMaxAlunos.getText().toString()));
        boolean sucesso;
        if (aulaId == -1) { sucesso = db.inserirAulaColetiva(ac); }
        else { ac.setId(aulaId); sucesso = db.atualizarAulaColetiva(ac); }
        Toast.makeText(this, sucesso ? "Salvo!" : "Erro.", Toast.LENGTH_SHORT).show();
        if (sucesso) finish();
    }
}
