package com.mealify.designarchmvcday1.data.product.model;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import com.google.gson.annotations.SerializedName;

@Entity
public class Product {
    @PrimaryKey
    @SerializedName("id")
    final int id;
    @ColumnInfo(name = "title")
    @SerializedName("title")
    final String title;
    @ColumnInfo(name = "price")
    @SerializedName("price")
    final String price;
    @ColumnInfo(name = "image_url")
    @SerializedName("thumbnail")
    final String imageUrl;

    @ColumnInfo(name = "category")
    @SerializedName("category")
    final String category;

    public Product(int id, String title, String price, String imageUrl, String category) {
        this.id = id;
        this.title = title;
        this.price = price;
        this.imageUrl = imageUrl;
        this.category = category;
    }

    public int getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public String getPrice() {
        return price;
    }
    public String getImageUrl() {
        return imageUrl;
    }
    public String getCategory() {
        return category;
    }


}
