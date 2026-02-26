package com.mealify.designarchmvcday1.data.product.datasources.local;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.mealify.designarchmvcday1.data.product.model.Product;

import java.util.List;

@Dao
public interface ProductsDao {
    @Query("SELECT * FROM product")
    LiveData<List<Product>> getAll();

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    void insert(Product product);

    @Delete
    void delete(Product product);
}
