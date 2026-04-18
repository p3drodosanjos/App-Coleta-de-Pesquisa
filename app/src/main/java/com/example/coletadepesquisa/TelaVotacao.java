package com.example.coletadepesquisa;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TelaVotacao extends AppCompatActivity {

    private RadioGroup rgCandidatos;
    private Button btnConfirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela_votacao);

        rgCandidatos = findViewById(R.id.rgCandidatos);
        btnConfirm = findViewById(R.id.btnConfirm);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnConfirm.setOnClickListener(v -> {
            int selectedId = rgCandidatos.getCheckedRadioButtonId();

            if (selectedId == -1) {
                Toast.makeText(this, "Por favor, selecione um candidato!", Toast.LENGTH_SHORT).show();
            } else {
                String voto = "";
                if (selectedId == R.id.rbCandidato1) voto = "Jorge Amado";
                else if (selectedId == R.id.rbCandidato2) voto = "Candidato 2";
                else if (selectedId == R.id.rbCandidato3) voto = "Candidato 3";
                else if (selectedId == R.id.rbCandidato4) voto = "Candidato 4";
                else if (selectedId == R.id.rbCandidato5) voto = "Candidato 5";
                else if (selectedId == R.id.rbBranco) voto = "Branco";
                else if (selectedId == R.id.rbNulo) voto = "Nulo";
                else if (selectedId == R.id.rbNaoSei) voto = "Não sei";

                Toast.makeText(this, "Voto confirmado em: " + voto, Toast.LENGTH_LONG).show();
                finish(); // Retorna para a tela principal
            }
        });
    }
}