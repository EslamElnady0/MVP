package com.mealify.designarchmvcday1.presentation.allproducts.view;

import com.mealify.designarchmvcday1.data.product.model.Product;

import java.util.List;

public interface AllProductsView {
    void toggleLoading(boolean isLoading);
    void onGetProductsSuccess(List<Product> products);
    void onGetProductsFailure(String errorMessage);
}
