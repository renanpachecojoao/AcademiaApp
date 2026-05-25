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
import com.example.academiaapp.activity.FormPlanoActivity;
import com.example.academiaapp.database.DatabaseHelper;
import com.example.academiaapp.model.Plano;

import java.util.List;

/**
 * Adapter para exibir lista de Planos no RecyclerView.
 */
public class PlanoAdapter extends RecyclerView.Adapter<PlanoAdapter.PlanoViewHolder> {

    private Context context;
    private List<Plano> listaPlanos;
    private DatabaseHelper db;

    public PlanoAdapter(Context context, List<Plano> listaPlanos) {
        this.context = context;
        this.listaPlanos = listaPlanos;
        this.db = new DatabaseHelper(context);
    }

    @NonNull
    @Override
    public PlanoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_plano, parent, false);
        return new PlanoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlanoViewHolder holder, int position) {
        Plano plano = listaPlanos.get(position);
        holder.tvNome.setText(plano.getNome());
        holder.tvValor.setText("R$ " + String.format("%.2f", plano.getValorMensal()) + "/mês");
        holder.tvDuracao.setText("Duração: " + plano.getDuracao() + " meses");

        holder.btnEditar.setOnClickListener(v -> {
            Intent intent = new Intent(context, FormPlanoActivity.class);
            intent.putExtra("plano_id", plano.getId());
            context.startActivity(intent);
        });

        holder.btnExcluir.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Excluir Plano")
                    .setMessage("Deseja excluir o plano " + plano.getNome() + "?")
                    .setPositiveButton("Sim", (dialog, which) -> {
                        db.excluirPlano(plano.getId());
                        listaPlanos.remove(position);
                        notifyItemRemoved(position);
                        notifyItemRangeChanged(position, listaPlanos.size());
                        Toast.makeText(context, "Plano excluído!", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Não", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return listaPlanos.size();
    }

    public static class PlanoViewHolder extends RecyclerView.ViewHolder {
        TextView tvNome, tvValor, tvDuracao;
        ImageButton btnEditar, btnExcluir;

        public PlanoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNome     = itemView.findViewById(R.id.tvNomePlano);
            tvValor    = itemView.findViewById(R.id.tvValorPlano);
            tvDuracao  = itemView.findViewById(R.id.tvDuracaoPlano);
            btnEditar  = itemView.findViewById(R.id.btnEditarPlano);
            btnExcluir = itemView.findViewById(R.id.btnExcluirPlano);
        }
    }
}
