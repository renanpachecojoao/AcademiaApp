package com.example.academiaapp.activity;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.example.academiaapp.R;
import com.example.academiaapp.adapter.AlunoAdapter;
import com.example.academiaapp.database.DatabaseHelper;
import com.example.academiaapp.model.Aluno;
import java.util.List;

/** Lista todos os alunos cadastrados com opcoes de editar/excluir */
public class ListaAlunosActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private AlunoAdapter adapter;
    private DatabaseHelper db;
    private List<Aluno> listaAlunos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_alunos);

        db = new DatabaseHelper(this);
        recyclerView = findViewById(R.id.recyclerAlunos);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        FloatingActionButton fab = findViewById(R.id.fabNovoAluno);
        fab.setOnClickListener(v -> startActivity(new Intent(this, FormAlunoActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Recarrega a lista ao voltar de qualquer tela
        listaAlunos = db.listarAlunos();
        adapter = new AlunoAdapter(this, listaAlunos);
        recyclerView.setAdapter(adapter);
    }
}
