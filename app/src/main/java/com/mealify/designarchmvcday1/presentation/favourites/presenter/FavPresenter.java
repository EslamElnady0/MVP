package com.mealify.designarchmvcday1.presentation.favourites.presenter;

import androidx.lifecycle.LiveData;

import com.mealify.designarchmvcday1.data.product.model.Product;

import java.util.List;

public interface FavPresenter {
    public void getFavProducts();
    public void deleteFromFav(Product product);
}
