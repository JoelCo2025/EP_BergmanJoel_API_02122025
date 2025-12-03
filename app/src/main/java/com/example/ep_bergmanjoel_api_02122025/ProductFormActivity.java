package com.example.ep_bergmanjoel_api_02122025;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProductFormActivity extends AppCompatActivity {

    private TextView textViewFormTitle;
    private TextInputEditText editTextTitle, editTextPrice, editTextCategory,
            editTextDescription, editTextImage;
    private Button buttonSave;
    private String productId = null;
    private boolean isEditMode = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_form);

        // Inicializar vistas
        textViewFormTitle = findViewById(R.id.textViewFormTitle);
        editTextTitle = findViewById(R.id.editTextTitle);
        editTextPrice = findViewById(R.id.editTextPrice);
        editTextCategory = findViewById(R.id.editTextCategory);
        editTextDescription = findViewById(R.id.editTextDescription);
        editTextImage = findViewById(R.id.editTextImage);
        buttonSave = findViewById(R.id.buttonSave);

        // Verificar si es modo edición
        productId = getIntent().getStringExtra("product_id");
        if (productId != null) {
            isEditMode = true;
            textViewFormTitle.setText("Editar Producto");
            buttonSave.setText("Actualizar Producto");
            loadProductData();
        } else {
            textViewFormTitle.setText("Nuevo Producto");
        }

        // Configurar botón guardar
        buttonSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validateFields()) {
                    if (isEditMode) {
                        updateProduct();
                    } else {
                        createProduct();
                    }
                }
            }
        });
    }

    private void loadProductData() {
        ApiClient.getApiService().getProduct(productId).enqueue(new Callback<Product>() {
            @Override
            public void onResponse(Call<Product> call, Response<Product> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Product product = response.body();
                    editTextTitle.setText(product.getTitle());
                    editTextPrice.setText(String.valueOf(product.getPrice()));
                    editTextCategory.setText(product.getCategory());
                    editTextDescription.setText(product.getDescription());
                    editTextImage.setText(product.getImage());
                }
            }

            @Override
            public void onFailure(Call<Product> call, Throwable t) {
                Toast.makeText(ProductFormActivity.this,
                        "Error al cargar datos", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private boolean validateFields() {
        if (editTextTitle.getText().toString().trim().isEmpty()) {
            editTextTitle.setError("Ingrese el título");
            return false;
        }
        if (editTextPrice.getText().toString().trim().isEmpty()) {
            editTextPrice.setError("Ingrese el precio");
            return false;
        }
        if (editTextCategory.getText().toString().trim().isEmpty()) {
            editTextCategory.setError("Ingrese la categoría");
            return false;
        }
        if (editTextDescription.getText().toString().trim().isEmpty()) {
            editTextDescription.setError("Ingrese la descripción");
            return false;
        }
        return true;
    }

    private void createProduct() {
        Product product = new Product();
        product.setTitle(editTextTitle.getText().toString().trim());
        product.setPrice(Double.parseDouble(editTextPrice.getText().toString().trim()));
        product.setCategory(editTextCategory.getText().toString().trim());
        product.setDescription(editTextDescription.getText().toString().trim());
        product.setImage(editTextImage.getText().toString().trim());
        product.setAvailability("InStock");

        ApiClient.getApiService().createProduct(product).enqueue(new Callback<Product>() {
            @Override
            public void onResponse(Call<Product> call, Response<Product> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(ProductFormActivity.this,
                            "Producto creado exitosamente", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(ProductFormActivity.this,
                            "Error al crear producto", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Product> call, Throwable t) {
                Toast.makeText(ProductFormActivity.this,
                        "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateProduct() {
        Product product = new Product();
        product.setTitle(editTextTitle.getText().toString().trim());
        product.setPrice(Double.parseDouble(editTextPrice.getText().toString().trim()));
        product.setCategory(editTextCategory.getText().toString().trim());
        product.setDescription(editTextDescription.getText().toString().trim());
        product.setImage(editTextImage.getText().toString().trim());

        ApiClient.getApiService().updateProduct(productId, product).enqueue(new Callback<Product>() {
            @Override
            public void onResponse(Call<Product> call, Response<Product> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(ProductFormActivity.this,
                            "Producto actualizado exitosamente", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(ProductFormActivity.this,
                            "Error al actualizar producto", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Product> call, Throwable t) {
                Toast.makeText(ProductFormActivity.this,
                        "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
