package com.mealify.designarchmvcday1.data.product.datasources.remote;

import com.mealify.designarchmvcday1.data.product.model.ProductsResponse;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ProductsService {
    @GET("/products")
    Call<ProductsResponse> getProducts();
}
