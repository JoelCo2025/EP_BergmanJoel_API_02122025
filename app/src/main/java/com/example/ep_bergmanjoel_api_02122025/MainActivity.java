package com.example.ep_bergmanjoel_api_02122025;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.card.MaterialCardView;

public class MainActivity extends AppCompatActivity {

    private MaterialCardView cardViewProducts;
    private MaterialCardView cardAddProduct;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicializar vistas
        cardViewProducts = findViewById(R.id.cardViewProducts);
        cardAddProduct = findViewById(R.id.cardAddProduct);

        // Configurar listeners
        cardViewProducts.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Ir a la lista de productos
                Intent intent = new Intent(MainActivity.this, ProductListActivity.class);
                startActivity(intent);
            }
        });

        cardAddProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Ir al formulario para agregar producto
                Intent intent = new Intent(MainActivity.this, ProductFormActivity.class);
                startActivity(intent);
            }
        });
    }
}