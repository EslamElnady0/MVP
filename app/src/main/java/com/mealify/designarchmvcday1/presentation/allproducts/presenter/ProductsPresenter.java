package com.mealify.designarchmvcday1.presentation.allproducts.presenter;

import com.mealify.designarchmvcday1.data.product.model.Product;

public interface ProductsPresenter {
   public void getProducts();
   public void insertIntoFav(Product product);

}
