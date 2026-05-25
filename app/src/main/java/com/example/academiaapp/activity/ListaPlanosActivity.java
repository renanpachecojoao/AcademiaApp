package com.example.academiaapp.activity;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.example.academiaapp.R;
import com.example.academiaapp.adapter.PlanoAdapter;
import com.example.academiaapp.database.DatabaseHelper;
import com.example.academiaapp.model.Plano;
import java.util.List;

public class ListaPlanosActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_planos);
        db = new DatabaseHelper(this);
        recyclerView = findViewById(R.id.recyclerPlanos);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        FloatingActionButton fab = findViewById(R.id.fabNovoPlano);
        fab.setOnClickListener(v -> startActivity(new Intent(this, FormPlanoActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        List<Plano> lista = db.listarPlanos();
        recyclerView.setAdapter(new PlanoAdapter(this, lista));
    }
}
