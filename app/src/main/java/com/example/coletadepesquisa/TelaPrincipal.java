package com.example.coletadepesquisa;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TelaPrincipal extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela_principal);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnStimulated = findViewById(R.id.btnStimulated);
        Button btnSpontaneous = findViewById(R.id.btnSpontaneous);
        Button btnFinish = findViewById(R.id.btnFinish);

        // Abre a Tela de Votação (Pesquisa Estimulada)
        btnStimulated.setOnClickListener(v -> {
            Intent intent = new Intent(TelaPrincipal.this, TelaVotacao.class);
            startActivity(intent);
        });

        btnSpontaneous.setOnClickListener(v -> showSpontaneousDialog());
        
        btnFinish.setOnClickListener(v -> showResults());
    }

    private void showSpontaneousDialog() {
        String[] opcoes = {"Candidato A", "Candidato B", "Outros", "Não sabe"};
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Pesquisa Espontânea");
        builder.setItems(opcoes, (dialog, which) -> {
            Toast.makeText(this, "Intenção registrada!", Toast.LENGTH_SHORT).show();
        });
        builder.show();
    }

    private void showResults() {
        new AlertDialog.Builder(this)
                .setTitle("Pesquisa Finalizada")
                .setMessage("As intenções de voto foram registradas no sistema.")
                .setPositiveButton("OK", (dialog, which) -> finish())
                .show();
    }
}