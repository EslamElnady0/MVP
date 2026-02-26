package com.mealify.designarchmvcday1.presentation.allproducts.view;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.mealify.designarchmvcday1.R;
import com.mealify.designarchmvcday1.data.product.datasources.local.ProductsLocalDataSource;
import com.mealify.designarchmvcday1.data.product.datasources.remote.ApiResponse;
import com.mealify.designarchmvcday1.data.product.datasources.remote.ProductsRemoteDataSources;
import com.mealify.designarchmvcday1.data.product.model.Product;
import com.mealify.designarchmvcday1.presentation.allproducts.presenter.ProductsPresenter;
import com.mealify.designarchmvcday1.presentation.allproducts.presenter.ProductsPresenterImpl;

import java.util.List;

public class AllProductsActivity extends AppCompatActivity implements ProductOnClickListener,AllProductsView{
    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private TextView errorTextView;
    private ProductsPresenter presenter;
    private  ProductAdapter adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_products);
        recyclerView = findViewById(R.id.rv_products);
        errorTextView = findViewById(R.id.tv_error);
        progressBar = findViewById(R.id.progress_circular);
        adapter = new ProductAdapter( this);
        recyclerView.setAdapter(adapter);
        presenter = new ProductsPresenterImpl(getApplicationContext(),this);
        presenter.getProducts();
    }

    @Override
    public void onFavClicked(Product product) {
        presenter.insertIntoFav(product);
        Toast.makeText(this, "Added to Favorites", Toast.LENGTH_SHORT).show();
    }
    @Override
    public void toggleLoading(boolean isLoading) {
        progressBar.setVisibility(isLoading ? VISIBLE : GONE);
        recyclerView.setVisibility(isLoading ? GONE : VISIBLE);
    }

    @Override
    public void onGetProductsSuccess(List<Product> products) {
        adapter.setProductList(products);
    }

    @Override
    public void onGetProductsFailure(String errorMessage) {
        errorTextView.setVisibility(VISIBLE);
        errorTextView.setText(errorMessage);
    }
}