package com.mealify.designarchmvcday1.data.product.model;

import java.util.List;

public class ProductsResponse {
    public final List<Product> products;
    public ProductsResponse(List<Product> products) {
        this.products = products;
    }
}
