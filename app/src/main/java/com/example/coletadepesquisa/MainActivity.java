package com.example.coletadepesquisa;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.splashscreen.SplashScreen;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Inicializa a Splash Screen do sistema (breve transição)
        SplashScreen splashScreen = SplashScreen.installSplashScreen(this);

        super.onCreate(savedInstanceState);
        
        // Define o layout da MainActivity que contém sua imagem retangular
        setContentView(R.layout.activity_main);

        // Handler para esperar 3 segundos (3000 milissegundos) exibindo a activity_main
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            // Após 3 segundos, inicia a tela de Login
            Intent intent = new Intent(MainActivity.this, Login.class);
            startActivity(intent);
            
            // Fecha a MainActivity para não voltar a ela
            finish();
        }, 3000);
    }
}