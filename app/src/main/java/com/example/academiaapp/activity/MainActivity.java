package com.example.academiaapp.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import com.example.academiaapp.R;
import com.example.academiaapp.database.DatabaseHelper;
import com.example.academiaapp.model.Aluno;
import com.example.academiaapp.model.Instrutor;
import com.example.academiaapp.model.Plano;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicializa o banco e cadastra dados iniciais se necessário
        DatabaseHelper db = new DatabaseHelper(this);
        seedDatabase(db);

        CardView cardAlunos      = findViewById(R.id.cardAlunos);
        CardView cardPlanos      = findViewById(R.id.cardPlanos);
        CardView cardInstrutores = findViewById(R.id.cardInstrutores);
        CardView cardTreinos     = findViewById(R.id.cardTreinos);
        CardView cardAvaliacoes  = findViewById(R.id.cardAvaliacoes);
        CardView cardAulas       = findViewById(R.id.cardAulas);

        cardAlunos.setOnClickListener(v -> startActivity(new Intent(this, ListaAlunosActivity.class)));
        cardPlanos.setOnClickListener(v -> startActivity(new Intent(this, ListaPlanosActivity.class)));
        cardInstrutores.setOnClickListener(v -> startActivity(new Intent(this, ListaInstrutoresActivity.class)));
        cardTreinos.setOnClickListener(v -> startActivity(new Intent(this, ListaTreinosActivity.class)));
        cardAvaliacoes.setOnClickListener(v -> startActivity(new Intent(this, ListaAvaliacoesActivity.class)));
        cardAulas.setOnClickListener(v -> startActivity(new Intent(this, ListaAulasColetivasActivity.class)));
    }

    private void seedDatabase(DatabaseHelper db) {
        List<Plano> planosExistentes = db.listarPlanos();
        if (planosExistentes.isEmpty()) {
            // Cadastra Planos no padrão Smart Fit
            db.inserirPlano(new Plano(0, "Plano Smart", 119.90, "Sem taxa de cancelamento | Área de musculação e aeróbicos | Smart Fit App", 12));
            db.inserirPlano(new Plano(0, "Plano Black", 139.90, "Treine em qualquer unidade | Cadeira de massagem | Leve um amigo | Camiseta exclusiva", 12));
            db.inserirPlano(new Plano(0, "Plano Fit", 99.90, "Acesso ilimitado à unidade de origem | Smart Fit App", 12));
            
            // Cadastra 5 Personals
            db.inserirInstrutor(new Instrutor(0, "Ricardo Silva", "Musculação e Hipertrofia", "11988887771", "Musculação"));
            db.inserirInstrutor(new Instrutor(0, "Amanda Lima", "Funcional e Pilates", "11988887772", "Coletivas"));
            db.inserirInstrutor(new Instrutor(0, "Bruno Garcia", "Boxe e Artes Marciais", "11988887773", "Lutas"));
            db.inserirInstrutor(new Instrutor(0, "Carla Souza", "Yoga e Meditação", "11988887774", "Bem-estar"));
            db.inserirInstrutor(new Instrutor(0, "Diego Ferreira", "Crossfit e HIIT", "11988887775", "Alta Intensidade"));
            
            // Recarrega listas para pegar os IDs
            List<Plano> planos = db.listarPlanos();
            List<Instrutor> instrutores = db.listarInstrutores();
            
            if (!planos.isEmpty() && !instrutores.isEmpty()) {
                int idPlanoBlack = planos.get(1).getId(); // Black
                int idInstrutor1 = instrutores.get(0).getId();

                // Cadastra 5 Alunos de exemplo
                db.inserirAluno(new Aluno(0, "João da Silva", 25, 80.5, 1.75, "Hipertrofia", "11999999991", idPlanoBlack));
                db.inserirAluno(new Aluno(0, "Maria Oliveira", 30, 65.0, 1.65, "Saúde", "11999999992", idPlanoBlack));
                db.inserirAluno(new Aluno(0, "Pedro Santos", 22, 70.0, 1.80, "Emagrecimento", "11999999993", idPlanoBlack));
                db.inserirAluno(new Aluno(0, "Ana Costa", 28, 58.0, 1.60, "Definição", "11999999994", idPlanoBlack));
                db.inserirAluno(new Aluno(0, "Carlos Souza", 35, 90.0, 1.85, "Condicionamento", "11999999995", idPlanoBlack));

                List<Aluno> alunos = db.listarAlunos();
                if (!alunos.isEmpty()) {
                    int idAluno1 = alunos.get(0).getId();

                    // Cadastra Aulas Coletivas
                    db.inserirAulaColetiva(new com.example.academiaapp.model.AulaColetiva(0, "Smart Shape", "08:00", idInstrutor1, "Manhã A", 20));
                    db.inserirAulaColetiva(new com.example.academiaapp.model.AulaColetiva(0, "Zumba", "18:30", idInstrutor1, "Noite B", 30));
                    db.inserirAulaColetiva(new com.example.academiaapp.model.AulaColetiva(0, "Fit Dance", "19:30", idInstrutor1, "Noite C", 25));

                    // Cadastra Avaliações Físicas
                    db.inserirAvaliacao(new com.example.academiaapp.model.Avaliacao(0, idAluno1, idInstrutor1, 80.5, 26.3, 18.5, "Excelente evolução, manter foco na dieta.", "25/05/2026"));
                }
            }
            Toast.makeText(this, "JR FIT: Dados carregados com sucesso!", Toast.LENGTH_LONG).show();
        }
    }
}
