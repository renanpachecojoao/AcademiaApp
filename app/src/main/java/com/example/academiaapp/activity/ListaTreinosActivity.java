package com.example.academiaapp.activity;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.example.academiaapp.R;
import com.example.academiaapp.adapter.TreinoAdapter;
import com.example.academiaapp.database.DatabaseHelper;
import com.example.academiaapp.model.Treino;
import java.util.List;

public class ListaTreinosActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_treinos);
        db = new DatabaseHelper(this);
        recyclerView = findViewById(R.id.recyclerTreinos);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        FloatingActionButton fab = findViewById(R.id.fabNovoTreino);
        fab.setOnClickListener(v -> startActivity(new Intent(this, FormTreinoActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        List<Treino> lista = db.listarTreinos();
        recyclerView.setAdapter(new TreinoAdapter(this, lista));
    }
}
