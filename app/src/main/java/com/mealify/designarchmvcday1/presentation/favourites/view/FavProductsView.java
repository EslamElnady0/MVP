package com.mealify.designarchmvcday1.presentation.favourites.view;

import androidx.lifecycle.LiveData;

import com.mealify.designarchmvcday1.data.product.model.Product;

import java.util.List;

public interface FavProductsView {
    void onGetFavProductsSuccess(LiveData<List<Product>> favProductsLiveData);
    void onDeleteFromFav();
}
