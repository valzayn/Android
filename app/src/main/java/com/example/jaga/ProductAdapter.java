package com.example.jaga;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import android.content.Intent;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    public interface OnCartChanged {
        void onAdd();
        void onRemove();
    }

    private List<Product> products;
    private OnCartChanged listener;

    public ProductAdapter(List<Product> products, OnCartChanged listener) {
        this.products = products;
        this.listener = listener;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView image;
        TextView title, description, price;
        TextView plus, minus, counter;

        LinearLayout counterLayout;

        public ViewHolder(View itemView) {
            super(itemView);

            image = itemView.findViewById(R.id.productImage);
            title = itemView.findViewById(R.id.productTitle);
            description = itemView.findViewById(R.id.productDescription);
            price = itemView.findViewById(R.id.productPrice);

            counterLayout = itemView.findViewById(R.id.counterLayout);

            plus = itemView.findViewById(R.id.plusButton);
            minus = itemView.findViewById(R.id.minusButton);
            counter = itemView.findViewById(R.id.counterText);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View view = LayoutInflater
                .from(parent.getContext())
                .inflate(R.layout.item_product, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {

        Product product = products.get(position);

        holder.title.setText(product.title);
        holder.description.setText(product.description);
        holder.price.setText(product.price + " ₽");
        holder.image.setImageResource(product.image);

        if (product.count > 0) {

            holder.price.setVisibility(View.GONE);
            holder.counterLayout.setVisibility(View.VISIBLE);
            holder.counter.setText(String.valueOf(product.count));

        } else {

            holder.price.setVisibility(View.VISIBLE);
            holder.counterLayout.setVisibility(View.GONE);

        }

        holder.price.setOnClickListener(v -> {

            product.count = 1;

            MainActivity.cart.add(product);

            holder.price.setVisibility(View.GONE);
            holder.counterLayout.setVisibility(View.VISIBLE);
            holder.counter.setText("1");

            if (listener != null) listener.onAdd();

        });

        holder.plus.setOnClickListener(v -> {

            product.count++;
            holder.counter.setText(String.valueOf(product.count));

            if (listener != null) listener.onAdd();

        });

        holder.minus.setOnClickListener(v -> {

            if (product.count > 0) {

                product.count--;
                holder.counter.setText(String.valueOf(product.count));

                if (listener != null) listener.onRemove();

                if (product.count == 0) {

                    MainActivity.cart.remove(product);

                    holder.counterLayout.setVisibility(View.GONE);
                    holder.price.setVisibility(View.VISIBLE);

                }
            }

        });

        holder.title.setOnClickListener(v -> {

            Intent intent = new Intent(v.getContext(), ProductDetailActivity.class);
            intent.putExtra("index", position);

            v.getContext().startActivity(intent);

        });

    }

    @Override
    public int getItemCount() {
        return products.size();
    }
}