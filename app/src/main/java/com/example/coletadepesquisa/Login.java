package com.example.coletadepesquisa;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

import java.util.Objects;

public class Login extends AppCompatActivity {

    private TextInputEditText etUser, etPassword;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        // Inicializar componentes
        etUser = findViewById(R.id.etUser);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnLogin.setOnClickListener(v -> {
            String user = Objects.requireNonNull(etUser.getText()).toString();
            String password = Objects.requireNonNull(etPassword.getText()).toString();

            if (validateLogin(user, password)) {
                // Login bem sucedido
                Toast.makeText(this, "Bem-vindo " + user, Toast.LENGTH_SHORT).show();
                // ALTERADO: Agora aponta para TelaPrincipal em vez de MainActivity
                Intent intent = new Intent(Login.this, TelaPrincipal.class);
                startActivity(intent);
                finish(); // Fecha a tela de login para não voltar ao apertar 'voltar'
            } else {
                // Login falhou
                Toast.makeText(this, "Usuário ou senha incorretos!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private boolean validateLogin(String user, String password) {
        if (user.equals("admin") && password.equals("admin")) {
            return true;
        }
        return user.equals("entrevistador") && password.equals("entrevistador");
    }
}