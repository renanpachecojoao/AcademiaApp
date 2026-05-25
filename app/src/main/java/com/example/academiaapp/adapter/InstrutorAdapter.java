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
import com.example.academiaapp.activity.FormInstrutorActivity;
import com.example.academiaapp.database.DatabaseHelper;
import com.example.academiaapp.model.Instrutor;

import java.util.List;

/** Adapter para exibir lista de Instrutores no RecyclerView. */
public class InstrutorAdapter extends RecyclerView.Adapter<InstrutorAdapter.InstrutorViewHolder> {

    private Context context;
    private List<Instrutor> listaInstrutores;
    private DatabaseHelper db;

    public InstrutorAdapter(Context context, List<Instrutor> listaInstrutores) {
        this.context = context;
        this.listaInstrutores = listaInstrutores;
        this.db = new DatabaseHelper(context);
    }

    @NonNull
    @Override
    public InstrutorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_instrutor, parent, false);
        return new InstrutorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull InstrutorViewHolder holder, int position) {
        Instrutor inst = listaInstrutores.get(position);
        holder.tvNome.setText(inst.getNome());
        holder.tvEspecialidade.setText("Especialidade: " + inst.getEspecialidade());
        holder.tvModalidade.setText("Modalidade: " + inst.getModalidade());

        holder.btnEditar.setOnClickListener(v -> {
            Intent intent = new Intent(context, FormInstrutorActivity.class);
            intent.putExtra("instrutor_id", inst.getId());
            context.startActivity(intent);
        });

        holder.btnExcluir.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Excluir Instrutor")
                    .setMessage("Deseja excluir " + inst.getNome() + "?")
                    .setPositiveButton("Sim", (dialog, which) -> {
                        db.excluirInstrutor(inst.getId());
                        listaInstrutores.remove(position);
                        notifyItemRemoved(position);
                        notifyItemRangeChanged(position, listaInstrutores.size());
                        Toast.makeText(context, "Instrutor excluído!", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Não", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() { return listaInstrutores.size(); }

    public static class InstrutorViewHolder extends RecyclerView.ViewHolder {
        TextView tvNome, tvEspecialidade, tvModalidade;
        ImageButton btnEditar, btnExcluir;

        public InstrutorViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNome          = itemView.findViewById(R.id.tvNomeInstrutor);
            tvEspecialidade = itemView.findViewById(R.id.tvEspecialidadeInstrutor);
            tvModalidade    = itemView.findViewById(R.id.tvModalidadeInstrutor);
            btnEditar       = itemView.findViewById(R.id.btnEditarInstrutor);
            btnExcluir      = itemView.findViewById(R.id.btnExcluirInstrutor);
        }
    }
}
