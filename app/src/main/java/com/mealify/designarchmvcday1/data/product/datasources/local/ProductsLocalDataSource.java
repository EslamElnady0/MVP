package com.mealify.designarchmvcday1.data.product.datasources.local;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.mealify.designarchmvcday1.db.AppDatabase;
import com.mealify.designarchmvcday1.data.product.model.Product;

import java.util.List;

public class ProductsLocalDataSource {
    public ProductsDao productsDao;
    public ProductsLocalDataSource(Context ctx) {
        this.productsDao = AppDatabase.getInstance(ctx).userDao();
    }

    public void insertProduct(Product product) {
        new Thread(){
            @Override
            public void run() {
                productsDao.insert(product);
            }
        }.start();
    }

    public  void deleteProduct(Product product) {
        new Thread(){
            @Override
            public void run() {
                productsDao.delete(product);
            }
        }.start();
    }

    public LiveData<List<Product>> productsLiveData() {
        return productsDao.getAll();
    }
}
