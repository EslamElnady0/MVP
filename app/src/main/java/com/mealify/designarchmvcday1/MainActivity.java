package com.mealify.designarchmvcday1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.mealify.designarchmvcday1.presentation.allproducts.view.AllProductsActivity;
import com.mealify.designarchmvcday1.presentation.favourites.view.FavProductsActivity;


public class MainActivity extends AppCompatActivity {

    Button exitBtn;
    Button allProductsBtn;
    Button favProductsBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initUI();
        exitBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
        allProductsBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, AllProductsActivity.class));
            }
        });
        favProductsBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
               startActivity(new Intent(MainActivity.this, FavProductsActivity.class));
            }
        });
    }

    private void initUI() {
        exitBtn = findViewById(R.id.btnExit);
        allProductsBtn = findViewById(R.id.btnGetAllMovies);
        favProductsBtn = findViewById(R.id.initUI);
    }

}