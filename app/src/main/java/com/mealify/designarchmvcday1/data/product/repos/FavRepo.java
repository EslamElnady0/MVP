package com.mealify.designarchmvcday1.data.product.repos;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.mealify.designarchmvcday1.data.product.datasources.local.ProductsLocalDataSource;
import com.mealify.designarchmvcday1.data.product.model.Product;

import java.util.List;

public class FavRepo {
    private ProductsLocalDataSource productsLocalDataSource;

    public FavRepo(Context ctx) {
        this.productsLocalDataSource = new ProductsLocalDataSource(ctx);
    }
    public void deleteProductFromFav(Product product) {
        productsLocalDataSource.deleteProduct(product);
    }
    public LiveData<List<Product>> getFavProducts() {
        return productsLocalDataSource.productsLiveData();
    }
}
