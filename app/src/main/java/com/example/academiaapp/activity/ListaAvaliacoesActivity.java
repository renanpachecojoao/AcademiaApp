package com.example.academiaapp.activity;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.example.academiaapp.R;
import com.example.academiaapp.adapter.AvaliacaoAdapter;
import com.example.academiaapp.database.DatabaseHelper;
import com.example.academiaapp.model.Avaliacao;
import java.util.List;

public class ListaAvaliacoesActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_avaliacoes);
        db = new DatabaseHelper(this);
        recyclerView = findViewById(R.id.recyclerAvaliacoes);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        FloatingActionButton fab = findViewById(R.id.fabNovaAvaliacao);
        fab.setOnClickListener(v -> startActivity(new Intent(this, FormAvaliacaoActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        List<Avaliacao> lista = db.listarAvaliacoes();
        recyclerView.setAdapter(new AvaliacaoAdapter(this, lista));
    }
}
