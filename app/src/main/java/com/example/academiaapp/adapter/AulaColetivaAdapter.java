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
import com.example.academiaapp.activity.FormAulaColetivaActivity;
import com.example.academiaapp.database.DatabaseHelper;
import com.example.academiaapp.model.AulaColetiva;

import java.util.List;

/** Adapter para exibir lista de Aulas Coletivas no RecyclerView. */
public class AulaColetivaAdapter extends RecyclerView.Adapter<AulaColetivaAdapter.AulaViewHolder> {

    private Context context;
    private List<AulaColetiva> listaAulas;
    private DatabaseHelper db;

    public AulaColetivaAdapter(Context context, List<AulaColetiva> listaAulas) {
        this.context = context;
        this.listaAulas = listaAulas;
        this.db = new DatabaseHelper(context);
    }

    @NonNull
    @Override
    public AulaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_aula_coletiva, parent, false);
        return new AulaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AulaViewHolder holder, int position) {
        AulaColetiva aula = listaAulas.get(position);
        holder.tvModalidade.setText(aula.getModalidade());
        holder.tvHorario.setText("Horário: " + aula.getHorario());
        holder.tvTurma.setText("Turma: " + aula.getTurma() + "  |  Máx: " + aula.getMaxAlunos() + " alunos");

        holder.btnEditar.setOnClickListener(v -> {
            Intent intent = new Intent(context, FormAulaColetivaActivity.class);
            intent.putExtra("aula_id", aula.getId());
            context.startActivity(intent);
        });

        holder.btnExcluir.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Excluir Aula")
                    .setMessage("Deseja excluir a aula de " + aula.getModalidade() + "?")
                    .setPositiveButton("Sim", (dialog, which) -> {
                        db.excluirAulaColetiva(aula.getId());
                        listaAulas.remove(position);
                        notifyItemRemoved(position);
                        notifyItemRangeChanged(position, listaAulas.size());
                        Toast.makeText(context, "Aula excluída!", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Não", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() { return listaAulas.size(); }

    public static class AulaViewHolder extends RecyclerView.ViewHolder {
        TextView tvModalidade, tvHorario, tvTurma;
        ImageButton btnEditar, btnExcluir;

        public AulaViewHolder(@NonNull View itemView) {
            super(itemView);
            tvModalidade = itemView.findViewById(R.id.tvModalidadeAula);
            tvHorario    = itemView.findViewById(R.id.tvHorarioAula);
            tvTurma      = itemView.findViewById(R.id.tvTurmaAula);
            btnEditar    = itemView.findViewById(R.id.btnEditarAula);
            btnExcluir   = itemView.findViewById(R.id.btnExcluirAula);
        }
    }
}
