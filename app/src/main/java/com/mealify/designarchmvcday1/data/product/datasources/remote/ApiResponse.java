package com.mealify.designarchmvcday1.data.product.datasources.remote;

public interface ApiResponse<T> {
    public void onSuccess(T data);
    public void onFailure(String errorMessage);
}
