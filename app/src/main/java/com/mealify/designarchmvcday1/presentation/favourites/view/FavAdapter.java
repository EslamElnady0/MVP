package com.mealify.designarchmvcday1.presentation.favourites.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.mealify.designarchmvcday1.R;
import com.mealify.designarchmvcday1.data.product.model.Product;

import java.util.List;

public class FavAdapter extends RecyclerView.Adapter<FavAdapter.ProductViewHolder> {

    private List<Product> productList;
    public FavOnClickListener favOnClickListener;

    public FavAdapter( FavOnClickListener favOnClickListener) {
        this.favOnClickListener = favOnClickListener;
    }

    public void setProductList(List<Product> productList) {
        this.productList = productList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_favorite, parent, false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        Product product = productList.get(position);
        holder.bind(product);
    }

    @Override
    public int getItemCount() {
        return productList != null ? productList.size() : 0;
    }

    class ProductViewHolder extends RecyclerView.ViewHolder {
        private ImageView productImageView;
        private TextView productTitleTextView;
        private TextView productCategoryTextView;
        private Button addToFavoritesButton;

        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            productImageView = itemView.findViewById(R.id.iv_fav_poster);
            productTitleTextView = itemView.findViewById(R.id.tv_fav_name);
            productCategoryTextView = itemView.findViewById(R.id.tv_fav_category);
            addToFavoritesButton = itemView.findViewById(R.id.btn_fav_delete);
        }

        public void bind(Product product) {
            productTitleTextView.setText(product.getTitle());
            productCategoryTextView.setText(product.getCategory());
            Glide.with(itemView)
                    .load(product.getImageUrl())
                    .into(productImageView);
            addToFavoritesButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (favOnClickListener != null) {
                        favOnClickListener.onFavClick(product);
                    }
                }
            });

        }
    }
}

