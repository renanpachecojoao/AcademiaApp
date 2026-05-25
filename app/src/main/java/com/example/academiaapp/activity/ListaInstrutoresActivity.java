package com.example.academiaapp.activity;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.example.academiaapp.R;
import com.example.academiaapp.adapter.InstrutorAdapter;
import com.example.academiaapp.database.DatabaseHelper;
import com.example.academiaapp.model.Instrutor;
import java.util.List;

public class ListaInstrutoresActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_instrutores);
        db = new DatabaseHelper(this);
        recyclerView = findViewById(R.id.recyclerInstrutores);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        FloatingActionButton fab = findViewById(R.id.fabNovoInstrutor);
        fab.setOnClickListener(v -> startActivity(new Intent(this, FormInstrutorActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        List<Instrutor> lista = db.listarInstrutores();
        recyclerView.setAdapter(new InstrutorAdapter(this, lista));
    }
}
