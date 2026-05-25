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
import com.example.academiaapp.activity.FormAvaliacaoActivity;
import com.example.academiaapp.database.DatabaseHelper;
import com.example.academiaapp.model.Avaliacao;

import java.util.List;

/** Adapter para exibir lista de Avaliações Físicas no RecyclerView. */
public class AvaliacaoAdapter extends RecyclerView.Adapter<AvaliacaoAdapter.AvaliacaoViewHolder> {

    private Context context;
    private List<Avaliacao> listaAvaliacoes;
    private DatabaseHelper db;

    public AvaliacaoAdapter(Context context, List<Avaliacao> listaAvaliacoes) {
        this.context = context;
        this.listaAvaliacoes = listaAvaliacoes;
        this.db = new DatabaseHelper(context);
    }

    @NonNull
    @Override
    public AvaliacaoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_avaliacao, parent, false);
        return new AvaliacaoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AvaliacaoViewHolder holder, int position) {
        Avaliacao av = listaAvaliacoes.get(position);
        holder.tvData.setText("Data: " + av.getDataAvaliacao());
        holder.tvPeso.setText("Peso: " + av.getPeso() + " kg  |  IMC: " + String.format("%.2f", av.getImc()));
        holder.tvGordura.setText("Gordura: " + av.getPercentualGordura() + "%");

        holder.btnEditar.setOnClickListener(v -> {
            Intent intent = new Intent(context, FormAvaliacaoActivity.class);
            intent.putExtra("avaliacao_id", av.getId());
            context.startActivity(intent);
        });

        holder.btnExcluir.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Excluir Avaliação")
                    .setMessage("Deseja excluir esta avaliação?")
                    .setPositiveButton("Sim", (dialog, which) -> {
                        db.excluirAvaliacao(av.getId());
                        listaAvaliacoes.remove(position);
                        notifyItemRemoved(position);
                        notifyItemRangeChanged(position, listaAvaliacoes.size());
                        Toast.makeText(context, "Avaliação excluída!", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Não", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() { return listaAvaliacoes.size(); }

    public static class AvaliacaoViewHolder extends RecyclerView.ViewHolder {
        TextView tvData, tvPeso, tvGordura;
        ImageButton btnEditar, btnExcluir;

        public AvaliacaoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvData     = itemView.findViewById(R.id.tvDataAvaliacao);
            tvPeso     = itemView.findViewById(R.id.tvPesoAvaliacao);
            tvGordura  = itemView.findViewById(R.id.tvGorduraAvaliacao);
            btnEditar  = itemView.findViewById(R.id.btnEditarAvaliacao);
            btnExcluir = itemView.findViewById(R.id.btnExcluirAvaliacao);
        }
    }
}
