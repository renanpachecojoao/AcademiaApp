package com.example.academiaapp.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.example.academiaapp.R;
import com.example.academiaapp.activity.FormAlunoActivity;
import com.example.academiaapp.database.DatabaseHelper;
import com.example.academiaapp.model.Aluno;

import java.util.List;

/**
 * Adapter responsável por conectar a lista de Alunos ao RecyclerView.
 * Cada item da lista exibe nome, objetivo e plano do aluno,
 * além dos botões de editar e excluir.
 */
public class AlunoAdapter extends RecyclerView.Adapter<AlunoAdapter.AlunoViewHolder> {

    private Context context;
    private List<Aluno> listaAlunos;
    private DatabaseHelper db;

    // Construtor recebe o contexto e a lista de alunos
    public AlunoAdapter(Context context, List<Aluno> listaAlunos) {
        this.context = context;
        this.listaAlunos = listaAlunos;
        this.db = new DatabaseHelper(context);
    }

    @NonNull
    @Override
    public AlunoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Infla (cria) o layout de cada item da lista
        View view = LayoutInflater.from(context).inflate(R.layout.item_aluno, parent, false);
        return new AlunoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AlunoViewHolder holder, int position) {
        // Pega o aluno da posição atual e preenche os campos do layout
        Aluno aluno = listaAlunos.get(position);
        holder.tvNome.setText(aluno.getNome());
        holder.tvObjetivo.setText("Objetivo: " + aluno.getObjetivo());
        holder.tvTelefone.setText("Tel: " + aluno.getTelefone());

        // Botão EDITAR — abre o formulário com os dados do aluno
        holder.btnEditar.setOnClickListener(v -> {
            Intent intent = new Intent(context, FormAlunoActivity.class);
            intent.putExtra("aluno_id", aluno.getId()); // passa o ID para carregar os dados
            context.startActivity(intent);
        });

        // Botão EXCLUIR — exibe confirmação antes de excluir
        holder.btnExcluir.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Excluir Aluno")
                    .setMessage("Deseja excluir o aluno " + aluno.getNome() + "?")
                    .setPositiveButton("Sim", (dialog, which) -> {
                        db.excluirAluno(aluno.getId());
                        listaAlunos.remove(position);
                        notifyItemRemoved(position);
                        notifyItemRangeChanged(position, listaAlunos.size());
                        Toast.makeText(context, "Aluno excluído!", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Não", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return listaAlunos.size();
    }

    /**
     * ViewHolder representa cada item (linha) do RecyclerView.
     * Ele guarda referências aos views para evitar findViewById repetido.
     */
    public static class AlunoViewHolder extends RecyclerView.ViewHolder {
        TextView tvNome, tvObjetivo, tvTelefone;
        ImageButton btnEditar, btnExcluir;

        public AlunoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNome      = itemView.findViewById(R.id.tvNomeAluno);
            tvObjetivo  = itemView.findViewById(R.id.tvObjetivoAluno);
            tvTelefone  = itemView.findViewById(R.id.tvTelefoneAluno);
            btnEditar   = itemView.findViewById(R.id.btnEditarAluno);
            btnExcluir  = itemView.findViewById(R.id.btnExcluirAluno);
        }
    }
}
