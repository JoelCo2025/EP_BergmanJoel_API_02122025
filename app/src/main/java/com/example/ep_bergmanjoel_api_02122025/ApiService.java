package com.example.ep_bergmanjoel_api_02122025;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.*;

public interface ApiService {

    // Obtener todos los productos
    @GET("api/products")
    Call<List<Product>> getProducts();

    // Obtener un producto por ID
    @GET("api/products/{id}")
    Call<Product> getProduct(@Path("id") String id);

    // Crear un nuevo producto
    @POST("api/products")
    Call<Product> createProduct(@Body Product product);

    // Actualizar un producto existente
    @PUT("api/products/{id}")
    Call<Product> updateProduct(@Path("id") String id, @Body Product product);

    // Eliminar un producto
    @DELETE("api/products/{id}")
    Call<Void> deleteProduct(@Path("id") String id);

    // Obtener productos por categoría
    @GET("api/products/category/{category}")
    Call<List<Product>> getProductsByCategory(@Path("category") String category);
}
