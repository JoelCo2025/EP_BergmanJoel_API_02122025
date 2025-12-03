package com.example.ep_bergmanjoel_api_02122025;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_DURATION = 2500; // 2.5 segundos

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Usar Handler para retrasar la transición
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Iniciar MainActivity después del splash
                Intent intent = new Intent(SplashActivity.this, MainActivity.class);
                startActivity(intent);
                finish(); // Cerrar SplashActivity
            }
        }, SPLASH_DURATION);
    }
}