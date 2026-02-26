package com.mealify.designarchmvcday1.data.product.datasources.remote;

import com.mealify.designarchmvcday1.data.product.model.Product;
import com.mealify.designarchmvcday1.data.product.model.ProductsResponse;
import com.mealify.designarchmvcday1.network.Network;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProductsRemoteDataSources {
    Network network = Network.getInstance();
    ProductsService service = network.productsService;

    public void getProducts(ApiResponse<List<Product>> apiResponse) {
        service.getProducts().enqueue(new Callback<ProductsResponse>() {
            @Override
            public void onResponse(Call<ProductsResponse> call, Response<ProductsResponse> response) {
                if (response.isSuccessful()) {
                    apiResponse.onSuccess(response.body().products);
                } else {
                    apiResponse.onFailure("Something went wrong");
                }
            }

            @Override
            public void onFailure(Call<ProductsResponse> call, Throwable t) {
                apiResponse.onFailure("Network Error: Couldn't get Products");
            }
        });
    }
}
