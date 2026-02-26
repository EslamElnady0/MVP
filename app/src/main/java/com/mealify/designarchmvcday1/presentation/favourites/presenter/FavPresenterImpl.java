package com.mealify.designarchmvcday1.presentation.favourites.presenter;

import android.content.Context;

import com.mealify.designarchmvcday1.data.product.repos.FavRepo;
import com.mealify.designarchmvcday1.data.product.model.Product;
import com.mealify.designarchmvcday1.presentation.favourites.view.FavProductsView;

public class FavPresenterImpl implements FavPresenter{
    private FavRepo favRepo;
    private FavProductsView favProductsView;

    public FavPresenterImpl(Context ctx, FavProductsView favProductsView) {
        this.favProductsView = favProductsView;
        this.favRepo = new FavRepo(ctx);
    }
    @Override
    public void getFavProducts() {
        favProductsView.onGetFavProductsSuccess(favRepo.getFavProducts());
    }

    @Override
    public void deleteFromFav(Product product) {
        favRepo.deleteProductFromFav(product);
        favProductsView.onDeleteFromFav();
    }
}
