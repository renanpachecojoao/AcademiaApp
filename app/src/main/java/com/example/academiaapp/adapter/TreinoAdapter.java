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
import com.example.academiaapp.activity.FormTreinoActivity;
import com.example.academiaapp.database.DatabaseHelper;
import com.example.academiaapp.model.Treino;

import java.util.List;

/** Adapter para exibir lista de Treinos no RecyclerView. */
public class TreinoAdapter extends RecyclerView.Adapter<TreinoAdapter.TreinoViewHolder> {

    private Context context;
    private List<Treino> listaTreinos;
    private DatabaseHelper db;

    public TreinoAdapter(Context context, List<Treino> listaTreinos) {
        this.context = context;
        this.listaTreinos = listaTreinos;
        this.db = new DatabaseHelper(context);
    }

    @NonNull
    @Override
    public TreinoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_treino, parent, false);
        return new TreinoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TreinoViewHolder holder, int position) {
        Treino treino = listaTreinos.get(position);
        holder.tvNome.setText(treino.getNome());
        holder.tvFrequencia.setText("Frequência: " + treino.getFrequenciaSemanal() + "x por semana");
        holder.tvDuracao.setText("Duração: " + treino.getDuracao() + " min");

        holder.btnEditar.setOnClickListener(v -> {
            Intent intent = new Intent(context, FormTreinoActivity.class);
            intent.putExtra("treino_id", treino.getId());
            context.startActivity(intent);
        });

        holder.btnExcluir.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Excluir Treino")
                    .setMessage("Deseja excluir o treino " + treino.getNome() + "?")
                    .setPositiveButton("Sim", (dialog, which) -> {
                        db.excluirTreino(treino.getId());
                        listaTreinos.remove(position);
                        notifyItemRemoved(position);
                        notifyItemRangeChanged(position, listaTreinos.size());
                        Toast.makeText(context, "Treino excluído!", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Não", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() { return listaTreinos.size(); }

    public static class TreinoViewHolder extends RecyclerView.ViewHolder {
        TextView tvNome, tvFrequencia, tvDuracao;
        ImageButton btnEditar, btnExcluir;

        public TreinoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNome       = itemView.findViewById(R.id.tvNomeTreino);
            tvFrequencia = itemView.findViewById(R.id.tvFrequenciaTreino);
            tvDuracao    = itemView.findViewById(R.id.tvDuracaoTreino);
            btnEditar    = itemView.findViewById(R.id.btnEditarTreino);
            btnExcluir   = itemView.findViewById(R.id.btnExcluirTreino);
        }
    }
}
