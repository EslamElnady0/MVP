package com.mealify.designarchmvcday1.data.product.repos;

import android.content.Context;

import com.mealify.designarchmvcday1.data.product.datasources.local.ProductsLocalDataSource;
import com.mealify.designarchmvcday1.data.product.datasources.remote.ApiResponse;
import com.mealify.designarchmvcday1.data.product.datasources.remote.ProductsRemoteDataSources;
import com.mealify.designarchmvcday1.data.product.model.Product;

import java.util.List;

public class ProductRepo {
    private ProductsRemoteDataSources productsRemoteDataSources;
    private ProductsLocalDataSource productsLocalDataSource;

    public ProductRepo(Context ctx) {
        this.productsRemoteDataSources = new ProductsRemoteDataSources();
        this.productsLocalDataSource = new ProductsLocalDataSource(ctx);
    }

    public void getProducts(ApiResponse<List<Product>> apiResponse) {
         productsRemoteDataSources.getProducts(apiResponse);
    }
    public void insertProductToFav(Product product) {
        productsLocalDataSource.insertProduct(product);
    }

}
