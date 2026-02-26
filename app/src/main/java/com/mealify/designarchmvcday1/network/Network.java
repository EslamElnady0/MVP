package com.mealify.designarchmvcday1.network;

import com.mealify.designarchmvcday1.data.product.datasources.remote.ProductsService;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class Network {

    private static Network instance = null;
    private static final String BASE_URL = "https://dummyjson.com/";
    public ProductsService productsService;
    private Network(){
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        productsService = retrofit.create(ProductsService.class);
    }

    public static Network getInstance() {
        if (instance == null) {
            instance = new Network();
        }
        return instance;
    }
}
