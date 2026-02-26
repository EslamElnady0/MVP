package com.mealify.designarchmvcday1.presentation.allproducts.presenter;

import android.content.Context;

import com.mealify.designarchmvcday1.data.product.repos.ProductRepo;
import com.mealify.designarchmvcday1.data.product.datasources.remote.ApiResponse;
import com.mealify.designarchmvcday1.data.product.model.Product;
import com.mealify.designarchmvcday1.presentation.allproducts.view.AllProductsView;

import java.util.List;

public class ProductsPresenterImpl implements ProductsPresenter{
    private ProductRepo productsRepo;
    private AllProductsView allProductsView;
    public ProductsPresenterImpl(Context ctx, AllProductsView allProductsView) {
        this.allProductsView = allProductsView;
        this.productsRepo = new ProductRepo(ctx);
    }

    @Override
    public void getProducts() {
        allProductsView.toggleLoading(true);
        productsRepo.getProducts(new ApiResponse<List<Product>>() {
            @Override
            public void onSuccess(List<Product> data) {
                allProductsView.toggleLoading(false);
                allProductsView.onGetProductsSuccess(data);
            }

            @Override
            public void onFailure(String errorMessage) {
                allProductsView.toggleLoading(false);
                allProductsView.onGetProductsFailure(errorMessage);
            }
        });
    }

    @Override
    public void insertIntoFav(Product product) {
        productsRepo.insertProductToFav(product);

    }
}
