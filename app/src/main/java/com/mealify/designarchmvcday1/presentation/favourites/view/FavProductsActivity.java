package com.mealify.designarchmvcday1.presentation.favourites.view;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.mealify.designarchmvcday1.R;
import com.mealify.designarchmvcday1.data.product.datasources.local.ProductsLocalDataSource;
import com.mealify.designarchmvcday1.data.product.model.Product;
import com.mealify.designarchmvcday1.presentation.favourites.presenter.FavPresenter;
import com.mealify.designarchmvcday1.presentation.favourites.presenter.FavPresenterImpl;

import java.util.List;

public class FavProductsActivity extends AppCompatActivity implements FavOnClickListener, FavProductsView{
    private RecyclerView recyclerView;
    private FavPresenter presenter;
    private FavAdapter adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fav_products);
        recyclerView = findViewById(R.id.rv_fav);
        presenter = new FavPresenterImpl(getApplicationContext(), this);

        adapter = new FavAdapter(this);
        recyclerView.setAdapter(adapter);
        presenter.getFavProducts();

    }

    @Override
    public void onFavClick(Product product) {
       presenter.deleteFromFav(product);
    }

    @Override
    public void onGetFavProductsSuccess(LiveData<List<Product>> favProductsLiveData) {
        favProductsLiveData.observe(this, new Observer<List<Product>>() {
            @Override
            public void onChanged(List<Product> products) {
                adapter.setProductList(products);
            }
        });
    }

    @Override
    public void onDeleteFromFav() {
        Toast.makeText(this, "Deleted Successfully", Toast.LENGTH_SHORT).show();
    }
}