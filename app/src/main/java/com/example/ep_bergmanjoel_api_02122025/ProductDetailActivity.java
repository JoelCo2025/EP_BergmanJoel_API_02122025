package com.example.ep_bergmanjoel_api_02122025;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.bumptech.glide.Glide;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProductDetailActivity extends AppCompatActivity {

    private ImageView imageViewProduct;
    private TextView textViewTitle, textViewPrice, textViewCategory, textViewDescription;
    private Button buttonEdit, buttonDelete;
    private ProgressBar progressBar;
    private String productId;
    private Product currentProduct;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        // Configurar Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Detalle del Producto");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // Inicializar vistas
        imageViewProduct = findViewById(R.id.imageViewProductDetail);
        textViewTitle = findViewById(R.id.textViewTitleDetail);
        textViewPrice = findViewById(R.id.textViewPriceDetail);
        textViewCategory = findViewById(R.id.textViewCategoryDetail);
        textViewDescription = findViewById(R.id.textViewDescriptionDetail);
        buttonEdit = findViewById(R.id.buttonEdit);
        buttonDelete = findViewById(R.id.buttonDelete);
        progressBar = findViewById(R.id.progressBarDetail);

        // Obtener ID del producto
        productId = getIntent().getStringExtra("product_id");

        if (productId != null) {
            loadProductDetail();
        }

        // Configurar botones
        buttonEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ProductDetailActivity.this, ProductFormActivity.class);
                intent.putExtra("product_id", productId);
                startActivity(intent);
            }
        });

        buttonDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                deleteProduct();
            }
        });
    }

    private void loadProductDetail() {
        progressBar.setVisibility(View.VISIBLE);

        ApiClient.getApiService().getProduct(productId).enqueue(new Callback<Product>() {
            @Override
            public void onResponse(Call<Product> call, Response<Product> response) {
                progressBar.setVisibility(View.GONE);

                if (response.isSuccessful() && response.body() != null) {
                    currentProduct = response.body();
                    displayProduct(currentProduct);
                } else {
                    Toast.makeText(ProductDetailActivity.this,
                            "Error al cargar el producto", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Product> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(ProductDetailActivity.this,
                        "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void displayProduct(Product product) {
        textViewTitle.setText(product.getTitle());
        textViewPrice.setText("$" + String.format("%.2f", product.getPrice()));
        textViewCategory.setText(product.getCategory());
        textViewDescription.setText(product.getDescription());

        // Cargar imagen con Glide
        Glide.with(this)
                .load(product.getImage())
                .placeholder(R.drawable.ic_placeholder)
                .error(R.drawable.ic_error)
                .into(imageViewProduct);
    }

    private void deleteProduct() {
        ApiClient.getApiService().deleteProduct(productId).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(ProductDetailActivity.this,
                            "Producto eliminado", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(ProductDetailActivity.this,
                            "Error al eliminar", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Toast.makeText(ProductDetailActivity.this,
                        "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (productId != null) {
            loadProductDetail();
        }
    }
}