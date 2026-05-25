package com.example.academiaapp.activity;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.example.academiaapp.R;
import com.example.academiaapp.adapter.AulaColetivaAdapter;
import com.example.academiaapp.database.DatabaseHelper;
import com.example.academiaapp.model.AulaColetiva;
import java.util.List;

public class ListaAulasColetivasActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_aulas);
        db = new DatabaseHelper(this);
        recyclerView = findViewById(R.id.recyclerAulas);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        FloatingActionButton fab = findViewById(R.id.fabNovaAula);
        fab.setOnClickListener(v -> startActivity(new Intent(this, FormAulaColetivaActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        List<AulaColetiva> lista = db.listarAulasColetivas();
        recyclerView.setAdapter(new AulaColetivaAdapter(this, lista));
    }
}
